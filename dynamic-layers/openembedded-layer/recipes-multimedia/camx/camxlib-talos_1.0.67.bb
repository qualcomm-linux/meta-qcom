PLATFORM = "talos"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "ce0c4c21ddaf59320af92e14cee90779b922f168164ee6fcdc3fd575708e41dc"
SRC_URI[camx.sha256sum] = "783bf686121dc9ab0334fa82cddd6d09ed0b84fb7a79bda87c9f599a896d7649"
SRC_URI[chicdk.sha256sum] = "a93b02488ba9d4bcd3c1d36ae7ca61b282d4493173143506e76f453d60b6939b"
SRC_URI[camxcommon.sha256sum] = "07557ef0415c2e0beff077ab7487fd8ec55796190a1c72319683efa7004cc160"
SRC_URI[camxtest.sha256sum] = "7af084dd48682c8d76b0d0bb5fd8fc966e81ad7917edb58b780495d179d9341c"

DEPENDS += " \
    opencv \
    sensinghub \
    userspace-resource-manager \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'virtual/libopencl1', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'virtual/egl virtual/libgles2', '', d)} \
"

do_install:append() {
    if ${@bb.utils.contains('DISTRO_FEATURES', 'opengl opencl', 'false', 'true', d)}; then
        rm -f ${D}${libdir}/camx/${PLATFORM}/camera/components/libiwarp*
        rm -f ${D}${libdir}/camx/${PLATFORM}/camera/components/libhidrx*
    fi
}
