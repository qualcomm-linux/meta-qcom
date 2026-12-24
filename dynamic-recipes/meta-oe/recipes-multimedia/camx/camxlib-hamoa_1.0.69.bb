PLATFORM = "hamoa"
PBT_BUILD_DATE = "261221"

require common.inc

SRC_URI[camxlib.sha256sum] = "88e422cbdceb7ce2812137244aa3467323eee7d3e8c9d85cb3ba505cf3440ad5"
SRC_URI[camx.sha256sum] = "083e60a3d3cb8b63c048db77e9e89f258c42f0bb14e9bc05f359e9b22b77fbac"
SRC_URI[chicdk.sha256sum] = "98277d9119655e7f22e7800ffd8d98b75ed7e808d49674aa917bc308b192b5ee"
SRC_URI[camxcommon.sha256sum] = "2b965a38c4867de977fe5c86bc3274a3b92a1da02ced86faa72babfd69ac2d1f"
SRC_URI[camxtest.sha256sum] = "c2639be1d156ce2ebf0e4d670ec3ed720ab08183511d34a5962a847bcd23ade8"

DEPENDS += "opencv4 userspace-resource-manager"

do_install:append() {
    # copy skel file
    install -d ${D}${datadir}/qcom
    cp -r ${S}/usr/share/qcom/x1e80100 ${D}${datadir}/qcom/
}
PACKAGE_BEFORE_PN += "${PN}-skel"
RDEPENDS:${PN} += "${PN}-skel"
FILES:${PN}-skel = "${datadir}/qcom"
# Algo librarires are pre-compiled, pre-stripped.
# Skipping QA checks: 'already-stripped', 'arch', 'libdir' because:
# - Library files are Pre-stripped  (already-stripped)
# - skel binaries/library are not AArch64 (arch mismatch)      (arch)
# - Files are installed under /usr/share (non-libdir path) (libdir)
# - .so symlink is used for runtime DSP usage, not a dev artifact (dev-so)
INSANE_SKIP:${PN}-skel += " arch libdir already-stripped dev-so"

# Preserve ${PN}-skel naming to avoid ambiguity in package identification.
DEBIAN_NOAUTONAME:${PN}-skel = "1"
