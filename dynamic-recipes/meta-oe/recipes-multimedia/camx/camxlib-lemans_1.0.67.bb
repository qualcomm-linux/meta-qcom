PLATFORM = "lemans"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "f14ee158792c508551254066a245c24cc6924581fd2a13636f995f1a157ec29b"
SRC_URI[camx.sha256sum] = "8bf5a71c95624568bcebbf4339138c9719684cf34859e69929cd1dd3a38879c9"
SRC_URI[chicdk.sha256sum] = "4ac5371636f8e849cfb37f2d0bb624673b189376bdd896064329cb6bde0768d0"
SRC_URI[camxcommon.sha256sum] = "c10c7ccc1ee31eb12d24f0cecbf85d88dafe6a283d9a270541d83171e300ef23"
SRC_URI[camxtest.sha256sum] = "e4687da470093d040ff887e2c2ae295e2e8b229e676da3ac725f800a11731481"

DEPENDS += " \
    opencv4 \
    userspace-resource-manager \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'virtual/libopencl1', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'virtual/egl virtual/libgles2', '', d)} \
"

do_install:append() {
    # Copy json only when /etc folder exists in ${S}
    if [ -d "${S}/etc" ]; then
        install -d ${D}${sysconfdir}/camera/test/NHX/
        cp -r ${S}/etc/camera/test/NHX/*.json ${D}${sysconfdir}/camera/test/NHX/
    fi

    # Remove OpenCL-dependent libraries when opencl is not enabled.
    if ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'false', 'true', d)}; then
        rm -f ${D}${libdir}/camx/${PLATFORM}/*.cl
        rm -f ${D}${libdir}/camx/${PLATFORM}/libmctf_cl_program.bin
        rm -f ${D}${libdir}/camx/${PLATFORM}/libmctfengine_stub*
    fi
}

RPROVIDES:${PN} = "camxlib-monaco"
PACKAGE_BEFORE_PN += "camx-nhx"

FILES:camx-nhx = "\
    ${bindir}/camera-nhx \
    ${sysconfdir}/camera/test/NHX/ \
"
# OpenCL-related camx files
CAMX_OPENCL_FILES = " \
    ${libdir}/camx/${PLATFORM}/*.cl \
    ${libdir}/camx/${PLATFORM}/libmctf_cl_program.bin \
"
FILES:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'opencl', '${CAMX_OPENCL_FILES}', '', d)}"

CAMXLIB_SKEL_SOCS = "qcs8300 sa8775p"
require camxlib-skel.inc
