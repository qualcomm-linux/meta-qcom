PLATFORM = "shikra"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "b8f545f1aeefd3e5658dba809eecada10e322d8b711e5690399dd3f7c2e7aabc"
SRC_URI[camx.sha256sum] = "ed1cfeaf9359c06ae61ec22b649452488a86d53d891cc49c7a7ca82c74d14098"
SRC_URI[chicdk.sha256sum] = "735ceb330d30661e005b6e9808a49af1ee2f5c7c9d6f604fc818bfc18e073d24"
SRC_URI[camxcommon.sha256sum] = "1a759894a0d9444774121b2675c20cc423f540ef50a5467df83199c1d1158a28"
SRC_URI[camxtest.sha256sum] = "35655f198f857142c7eb2837274843fc16c86773834ae129d8338273518c7817"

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
