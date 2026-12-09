PLATFORM = "hamoa"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "265f0e5e87426037deec840d4e61bc730067388b0cb6708fc3a7fc0397823a0a"
SRC_URI[camx.sha256sum] = "339180022d296486bf3d502934186f380f894d4af85f296de5634dfd3390bc87"
SRC_URI[chicdk.sha256sum] = "b1dcdcdd18d50f49f0658aa25f922b9c7130642a0045eddf35417281ea432468"
SRC_URI[camxcommon.sha256sum] = "f30ca32c23cd9d3210cd2f30776ed8a7c90914c7495c0826de1692fb9f30a43c"
SRC_URI[camxtest.sha256sum] = "690e1e55d9fb64af042bbe583b28b838e2ab4b07d6581630f6d13097805c525e"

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
