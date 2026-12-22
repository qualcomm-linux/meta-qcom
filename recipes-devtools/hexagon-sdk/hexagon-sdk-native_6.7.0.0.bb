SUMMARY = "Qualcomm Hexagon SDK (DSP cross-toolchain and headers)"
DESCRIPTION = "Native Hexagon SDK providing the hexagon-clang cross-toolchain, \
CMake helpers (hexagon_fun.cmake), QuRT runtime libraries and headers needed \
to build Hexagon DSP/HTP skel binaries as part of other recipes' builds. \
Build-time only -- nothing from this SDK ships to the target device."
HOMEPAGE = "https://docs.qualcomm.com/bundle/publicresource/topics/80-62010-1/introduction.html"
LICENSE = "CLOSED"

inherit native

FETCHCMD_wget = "wget --tries=5 --timeout=1000"

SRC_URI = "https://softwarecenter.qualcomm.com/api/download/software/sdks/Hexagon_SDK/Linux/Debian/${PV}/Hexagon_SDK_Linux_${@oe.utils.trim_version(d.getVar('PV'), 3)}.zip"
SRC_URI[sha256sum] = "3289f658c77f5048e4068dccb18375c6f6471ec616f21e1208d64f1eaca1d0eb"

S = "${UNPACKDIR}/Hexagon_SDK/${PV}"

COMPATIBLE_HOST = "x86_64.*-linux"

do_compile() {
    oe_runmake -C ${S}/ipc/fastrpc/qaic
}

do_install() {
    install -d ${D}${libexecdir}/hexagon-sdk
    cp -r ${S}/. ${D}${libexecdir}/hexagon-sdk/
}

INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_SYSROOT_STRIP = "1"
INSANE_SKIP:${PN} += "already-stripped arch ldflags"
