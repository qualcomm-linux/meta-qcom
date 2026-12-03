PLATFORM = "shikra"
PBT_BUILD_DATE = "261127"

require common.inc

SRC_URI[camxlib.sha256sum] = "a7d926cf92d96955b13f5fe0cf643d67419bf08d37fa699febef601e8ffc3e14"
SRC_URI[camx.sha256sum] = "8c016e93072b605ffd5bb5f8b302d87dc2c46928547d910a41a77f4c880b7523"
SRC_URI[chicdk.sha256sum] = "113d1be3dafa3d68952c60dcbf1cbfbee25ec499cd231349d44c4c48d55396af"
SRC_URI[camxcommon.sha256sum] = "dd2494a65ebb8c23413619805f2eeb23792e728ac12dcd5349ecd89705f7cc16"
SRC_URI[camxtest.sha256sum] = "c63e2c99102728834d458e6978f7d1b8d0b33775a71d090176e0b134b8776c2a"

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
