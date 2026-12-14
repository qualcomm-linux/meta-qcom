#!/usr/bin/env python3
# Copyright (c) Qualcomm Technologies, Inc. and/or its subsidiaries.
# SPDX-License-Identifier: MIT
#
# Usage: download-artifacts.py PATTERN DEST
#
# Download the artifacts of the current workflow run whose names match the
# glob PATTERN, each into DEST/<name>/ as gh run download --pattern does.
#
# The artifact storage intermittently answers a request with 503 "Egress is
# over the account limit" while the requests around it succeed, so each
# artifact is retried on its own, a few at a time; gh run download gives up
# on the first error.
#
# print-build-output runs this script by its path, also for the layers that
# use that action from master, so do not move it.

import fnmatch
import io
import os
import re
import shutil
import subprocess
import sys
import tempfile
import threading
import time
import zipfile
from concurrent.futures import ThreadPoolExecutor

WORKERS = 4
DELAYS = [5, 10, 20, 40, 80]

failed = threading.Event()


class Error(Exception):
    pass


def gh_api(*args):
    p = subprocess.run(["gh", "api", *args], capture_output=True)
    if p.returncode:
        # Drop the signed query string of the storage URL from the message.
        raise Error(re.sub(r"\?[^\s)]*", "", p.stderr.decode(errors="replace").strip()))
    return p.stdout


def retry(what, fn):
    """Return fn(), retrying it on errors; None once it keeps failing."""
    for delay in DELAYS + [None]:
        if failed.is_set():
            return None
        try:
            return fn()
        except (Error, zipfile.BadZipFile) as e:
            if delay is None:
                print(f"::error::{what}: {e}", flush=True)
                failed.set()
                return None
            print(f"{what}: {e}; retrying in {delay} s", flush=True)
            time.sleep(delay)


def fetch(repo, artifact_id, dest):
    tmp = tempfile.mkdtemp(prefix=".", dir=os.path.dirname(dest))
    try:
        data = gh_api(f"repos/{repo}/actions/artifacts/{artifact_id}/zip")
        zipfile.ZipFile(io.BytesIO(data)).extractall(tmp)
        os.rename(tmp, dest)
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


def main():
    pattern, dest = sys.argv[1:]
    repo = os.environ["GITHUB_REPOSITORY"]
    run = os.environ["GITHUB_RUN_ID"]

    listing = retry("listing artifacts", lambda: gh_api(
        "--paginate", "--jq", '.artifacts[] | select(.expired | not) | "\\(.id) \\(.name)"',
        f"repos/{repo}/actions/runs/{run}/artifacts?per_page=100"))
    if listing is None:
        sys.exit(1)
    wanted = {}
    for line in listing.decode().splitlines():
        artifact_id, name = line.split(" ", 1)
        if fnmatch.fnmatchcase(name, pattern):
            wanted.setdefault(name, artifact_id)
    if not wanted:
        print(f"No artifact matches {pattern}")
        return

    os.makedirs(dest, exist_ok=True)
    print(f"Downloading {len(wanted)} artifacts matching {pattern}", flush=True)
    with ThreadPoolExecutor(WORKERS) as ex:
        list(ex.map(lambda n: retry(n, lambda: fetch(repo, wanted[n], os.path.join(dest, n))), sorted(wanted)))
    if failed.is_set():
        sys.exit(1)


main()
