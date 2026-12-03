PLATFORM = "nord"
PBT_BUILD_DATE = "261127"

require common.inc

SRC_URI[camxlib.sha256sum] = "82060be92de80281650e3a93b2940ded1b5cb425be38c427d55ea1910fd78daa"
SRC_URI[camx.sha256sum] = "2e771cf21e3581cd7403d9ecad47616646498029a06b883a70d504e606ba6600"
SRC_URI[chicdk.sha256sum] = "2bcece24d96b7dad17210b9b09471c45be2a15f5c58e3c08cf4c51999b1feb8b"
SRC_URI[camxcommon.sha256sum] = "1a01a9db710bcba62e3c82ffa16265a17f04ce3176e10c96206bd7ac780268c2"
SRC_URI[camxtest.sha256sum] = "9bd262dcc57c9238b501f9e9a01938128bc0ed3cfd890b6c015699b939aca2e5"

DEPENDS += "opencv userspace-resource-manager"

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
