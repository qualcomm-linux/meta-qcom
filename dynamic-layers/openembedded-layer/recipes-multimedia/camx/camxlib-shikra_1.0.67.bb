PLATFORM = "shikra"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "1cb74a6482fdb690b9b83f0ea146363f7d34b31b7e5e682a9a7187c726139e3c"
SRC_URI[camx.sha256sum] = "41ef20b97a292d5b7bd76f546e785a78aa4e43c944f12e5522aa14ed2099e2b7"
SRC_URI[chicdk.sha256sum] = "f3b35fcda91489d8f595852997cad6490cf874ac96587558f1dfc7ae8566890b"
SRC_URI[camxcommon.sha256sum] = "8f0c2f234a84a8aa2d073b3fe9307c4b2a06495a5c36db325737ea1ed408b27b"
SRC_URI[camxtest.sha256sum] = "ffc1f82978a9a0ec07ed6e47a47bf8e1ba7dda40f35ebd019e248d5882c7895c"

DEPENDS += " \
    opencv \
    sensinghub \
    userspace-resource-manager \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'virtual/libopencl1', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'virtual/egl virtual/libgles2', '', d)} \
"

do_install:append() {
    # Remove OpenCL-dependent libraries when opencl is not enabled.
    if ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'false', 'true', d)}; then
        rm -f ${D}${libdir}/camx/${PLATFORM}/camera/components/com.qti.node.gpu*
    fi
}
