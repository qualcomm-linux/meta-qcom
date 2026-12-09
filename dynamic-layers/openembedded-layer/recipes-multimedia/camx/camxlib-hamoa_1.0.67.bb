PLATFORM = "hamoa"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "e935354a842b4342b848c3d90a0fb79c1783581c8f1dabc3a3292a960b5e6f17"
SRC_URI[camx.sha256sum] = "83151e0ff6d2ecc4af8c47c515c98b2aeca7cfa8c2666014a12ab9bc6972f3aa"
SRC_URI[chicdk.sha256sum] = "83ce469e9a83c44c4054f51d73314cbf44c952e8c3352a1007da683a92d297d1"
SRC_URI[camxcommon.sha256sum] = "51e14a3b86a6e11f0027e266b075db000da6de7ba51e58d3a0f48d3f753d5a2e"
SRC_URI[camxtest.sha256sum] = "b6a76b8e32b70be7726a3759da30c6059a95d2d2d8753f250232875ed3c4f62a"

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
