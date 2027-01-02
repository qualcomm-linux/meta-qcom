HEXAGON_SDK_ROOT = "${STAGING_DIR_NATIVE}${libexecdir}/hexagon-sdk"

PACKAGECONFIG[hexagon] = "-DGGML_HEXAGON=ON -DHEXAGON_SDK_ROOT=${HEXAGON_SDK_ROOT} -DPREBUILT_LIB_DIR=none,-DGGML_HEXAGON=OFF,python3-native hexagon-sdk-native,"

# The Hexagon SDK ships x86-64 host tools only, so drop the feature elsewhere
# instead of failing on an unbuildable hexagon-sdk-native.
PACKAGECONFIG:remove = "${@'' if d.getVar('BUILD_ARCH') == 'x86_64' else 'hexagon'}"

HEXAGON_ENABLED = "${@bb.utils.contains('PACKAGECONFIG', 'hexagon', '1', '', d)}"

# hexagon-clang rejects some of the flags OE adds, and the nested cmake that
# builds the DSP skels only inherits them through the environment. Clearing
# them here reaches that build alone; the aarch64 flags are already cached by
# the outer do_configure.
do_compile:prepend() {
    if [ -n "${HEXAGON_ENABLED}" ]; then
        unset CFLAGS CXXFLAGS CPPFLAGS LDFLAGS
    fi
}

INHIBIT_SYSROOT_STRIP = "${HEXAGON_ENABLED}"
INHIBIT_PACKAGE_STRIP_FILES += "${PKGD}${libdir}/libggml-htp-v73.so ${PKGD}${libdir}/libggml-htp-v75.so ${PKGD}${libdir}/libggml-htp-v79.so ${PKGD}${libdir}/libggml-htp-v81.so ${PKGD}${libdir}/libggml-htp-v85.so"

PACKAGES =+ "${@'${PN}-htp' if d.getVar('HEXAGON_ENABLED') else ''}"
FILES:${PN}-htp = "${libdir}/libggml-htp-*.so"
INSANE_SKIP:${PN}-htp = "arch buildpaths ldflags file-rdeps"
RDEPENDS:${PN} += "${@'${PN}-htp' if d.getVar('HEXAGON_ENABLED') else ''}"
