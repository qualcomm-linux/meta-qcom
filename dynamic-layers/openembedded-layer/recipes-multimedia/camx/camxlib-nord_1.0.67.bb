PLATFORM = "nord"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "ae8f7f9304aa68a58f2f3d13770be93fce4fee8f1016d5761bea97d9169c7010"
SRC_URI[camx.sha256sum] = "f1e18229a983e215347a31d51a2ecbf50c117f3c29d70de090a59ec8631549aa"
SRC_URI[chicdk.sha256sum] = "cd7935106e292124b08905ae5b3eccc519234b8dbf73302065762d8ef2b1b773"
SRC_URI[camxcommon.sha256sum] = "b891b758c0c9b22d7b23b9ab9d814fdcc1dc40df0a68db9f9467e19ff10f40de"
SRC_URI[camxtest.sha256sum] = "737b941036cc16bfb64d649e4f577e705d6981829ddbe09d39d0f54d3020c3c7"

DEPENDS += "opencv userspace-resource-manager"

do_install:append() {
    # copy Deep Learning based binary
    cp -r ${S}/usr/share/camx ${D}${datadir}
    # copy skel file
    install -d ${D}${datadir}/qcom
    cp -r ${S}/usr/share/qcom/nord ${D}${datadir}/qcom/
	
    # Workaround: the prebuilt camxlib-nord tarball still installs
    # libbitml_nsp_73na_skel.so under the legacy *-Embedded path.
    # Relocate it to the path fastrpc expects until the prebuilt is rebuilt.
    install -d ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride/dsp/cdsp
    mv ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride-Embedded/dsp/cdsp/libbitml_nsp_73na_skel.so \
        ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride/dsp/cdsp/
    rmdir ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride-Embedded/dsp/cdsp \
          ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride-Embedded/dsp \
          ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride-Embedded
}
PACKAGE_BEFORE_PN += "${PN}-skel"
RDEPENDS:${PN} += "${PN}-skel"
FILES:${PN}-skel = "\
    ${datadir}/camx \
    ${datadir}/qcom \
"
# - skel binaries/library are not AArch64 (arch mismatch)      (arch)
# - Files are installed under /usr/share (non-libdir path) (libdir)
# Skipping QA checks:'ldflags' because:
# - Libraries are prebuilt dsp binary
INSANE_SKIP:${PN}-skel += " arch libdir ldflags"

# Preserve ${PN}-skel naming to avoid ambiguity in package identification.
DEBIAN_NOAUTONAME:${PN}-skel = "1"
# skel is dsp binary not AArch64, so skip file dependency scanning
SKIP_FILEDEPS:${PN}-skel = "1"
