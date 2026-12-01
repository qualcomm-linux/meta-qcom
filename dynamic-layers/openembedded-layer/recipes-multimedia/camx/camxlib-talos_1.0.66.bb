PLATFORM = "talos"
PBT_BUILD_DATE = "261127"

require common.inc

SRC_URI[camxlib.sha256sum] = "917f402a5a0492ab800e4f865bc000df22ac249d817f48b503b1ff229663befb"
SRC_URI[camx.sha256sum] = "e08f199f9a534af76da25a1b54c6137721df989fc3bd8fd43f2287edf8da2a1e"
SRC_URI[chicdk.sha256sum] = "168bf90fe17476d39673e0471039fe3f4b573b2d0574bdd60d94004cddea7718"
SRC_URI[camxcommon.sha256sum] = "b7423b884255576bc523f934e72011fc51638c0a3aba74ce2c4c7c86595ba5ec"
SRC_URI[camxtest.sha256sum] = "4bfeaa12d85f8255f9d721a6be34284122fc3c8875e2d2f5f0eeab533a080c22"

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
