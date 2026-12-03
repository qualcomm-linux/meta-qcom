PLATFORM = "hamoa"
PBT_BUILD_DATE = "261127"

require common.inc

SRC_URI[camxlib.sha256sum] = "1aeff747f3fa2d49279972701b8b21744808a3c41df76df5b39664215ded21b5"
SRC_URI[camx.sha256sum] = "0e83b42c458e421ec5b869a48545ad9924bbdf09a047a249e463d3395c0d3ea7"
SRC_URI[chicdk.sha256sum] = "2f4bd8b260968aeded0e899d6c73fece3746ac5def7e60dad1567ff012ffa186"
SRC_URI[camxcommon.sha256sum] = "8c2ed783127698ca6b36180305bf56f67d26b2ae0c77cfe4fb266520c459dc38"
SRC_URI[camxtest.sha256sum] = "8f0c3b16295e6c17d16c17b69be7fc67e72cd85f1dc67555ddfd4ae539efae11"

DEPENDS += "opencv userspace-resource-manager"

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
