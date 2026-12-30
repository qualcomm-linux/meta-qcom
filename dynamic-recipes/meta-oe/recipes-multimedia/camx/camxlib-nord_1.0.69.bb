PLATFORM = "nord"
PBT_BUILD_DATE = "261221"

require common.inc

SRC_URI[camxlib.sha256sum] = "cd11bb0031d9926e24d8af20576716196655188c21d0f20815c7cf9d25104f84"
SRC_URI[camx.sha256sum] = "d4401db325de8e1d0036f18e732ca4febcab1ccb218d44efe9ba7d0dd1b5c18a"
SRC_URI[chicdk.sha256sum] = "c39ee3c9f570f65b00a4b085c033e95de028c23f01dab8ad9448713525282edf"
SRC_URI[camxcommon.sha256sum] = "1d3d5a8487e35c0030928c5e0b6fb331ffd21b4bb436443b24ddf26901cac43e"
SRC_URI[camxtest.sha256sum] = "f2223d39c1658a3cf93e6898e6abf3d8a9afbae87fd998bf079f76a6da9dce01"

DEPENDS += "opencv4 userspace-resource-manager"

do_install:append() {
    # copy Deep Learning based binary
    cp -r ${S}/usr/share/camx ${D}${datadir}
    # copy skel file
    install -d ${D}${datadir}/qcom
    cp -r ${S}/usr/share/qcom/nord ${D}${datadir}/qcom/
}
PACKAGE_BEFORE_PN += "${PN}-skel"
RDEPENDS:${PN} += "${PN}-skel"
FILES:${PN}-skel = "\
    ${datadir}/camx \
    ${datadir}/qcom \
"
# - skel binaries/library are not AArch64 (arch mismatch)      (arch)
# - Files are installed under /usr/share (non-libdir path) (libdir)
# Skipping QA checks:'ldflags' because:
# - Libraries are prebuilt dsp binary 
INSANE_SKIP:${PN}-skel += " arch libdir ldflags"

# Preserve ${PN}-skel naming to avoid ambiguity in package identification.
DEBIAN_NOAUTONAME:${PN}-skel = "1"
# skel is dsp binary not AArch64, so skip file dependency scanning
SKIP_FILEDEPS:${PN}-skel = "1"
