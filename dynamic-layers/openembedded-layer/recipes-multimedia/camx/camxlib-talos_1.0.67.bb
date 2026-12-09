PLATFORM = "talos"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "fd1437c2daad0bf6bc00721360dce100d02a9550ca95a5b5932dd0f3999abf12"
SRC_URI[camx.sha256sum] = "a5938eb69d3df2482fb9a889c690dfeb0aecdfa2bcea6bd88d842490bae86e54"
SRC_URI[chicdk.sha256sum] = "3e651560ed380bbaa42a2c4980e3e16b2f994c63c23c7f8dfcc3dbb274e347ba"
SRC_URI[camxcommon.sha256sum] = "15af78c8dd8a0fbf52b2d666b53d3bdad84fb41883aa5d4e11a86fe655230ef6"
SRC_URI[camxtest.sha256sum] = "50cb823b1d34bcdfde2598ba60b22bec9bd59ec89f02f1e7cdce1aca8cd0b152"

DEPENDS += " \
    opencv4 \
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
