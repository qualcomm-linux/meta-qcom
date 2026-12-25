PLATFORM = "shikra"
PBT_BUILD_DATE = "261221"

require common.inc

SRC_URI[camxlib.sha256sum] = "73cb40826fb37e69eecef8aa4da3de2864397d376e16f5315538b0e4c95f824f"
SRC_URI[camx.sha256sum] = "afe20363d645bf67c4b1564ed7e8591a7cb1c0c1dce9d95f432dbccf3216aa46"
SRC_URI[chicdk.sha256sum] = "8e336f0d86e6f1f5162b3692952af643ae1f9a96b6567ceb9d00b2bc3d495d25"
SRC_URI[camxcommon.sha256sum] = "7cc3d39aa1c70fc23e1b0f6aa927f0aca36b3840e5d427238337d9d9523cac42"
SRC_URI[camxtest.sha256sum] = "b926d189e52803637ca8518ecfb68d06e57c46fff4c77797fe3a8e23155d7890"

DEPENDS += " \
    opencv4 \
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
