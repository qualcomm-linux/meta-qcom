require hexagon-dsp-binaries.inc

LIC_FILES_CHKSUM = "\
    file://LICENSE.MIT;md5=3e312ffe200717dca92f8cec0dae6290 \
    file://LICENSE.qcom;md5=56e86b6c508490dadc343f39468b5f5e \
    file://LICENSE.qcom-2;md5=165287851294f2fb8ac8cbc5e24b02b0 \
    file://WHENCE;md5=8d39069505ee0d967e29d9b71dad3f82  \
"

SRC_URI += "\
    file://0001-nord-add-links-for-IQ10-RRD-platform.patch \
    file://0001-hawi-update-adsp-cdsp-dynamic-modules.patch \
"

SRCREV = "862bb2be09dbd2e7f1c3f80cd0a384bb5aef1b34"

# 0001-hawi-update-adsp-cdsp-dynamic-modules.patch carries git binary
# diffs for the updated .so/executable blobs, which quilt (bitbake's
# default PATCHTOOL) cannot apply.
PATCHTOOL = "git"
