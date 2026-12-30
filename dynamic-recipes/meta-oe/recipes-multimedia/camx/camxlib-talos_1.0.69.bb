PLATFORM = "talos"
PBT_BUILD_DATE = "261221"

require common.inc

SRC_URI[camxlib.sha256sum] = "b9fb09e322302be871537f396e19ed709bbb903ed6cec8093fcba393eae454cb"
SRC_URI[camx.sha256sum] = "ac20ee2064904b7bc355bff938b06337faf0601b779df94f1f66925d8b67fe76"
SRC_URI[chicdk.sha256sum] = "b52a9d57d6a08a48e6d884d8ebeafb951074efd9f53e95e956d8687a1bafe216"
SRC_URI[camxcommon.sha256sum] = "54cd47dbc8a338b8b7b8dd5b10b020998f866cfa210456ebae07acea14c149db"
SRC_URI[camxtest.sha256sum] = "13441f473988c9441a384e0b32a0244709c0a94beb2046679c23c5340d353a80"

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
