PLATFORM = "nord"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "e4bf11e091014f89f4cdc1371e08a9fbb6611acc8c637693481505ba85fcb770"
SRC_URI[camx.sha256sum] = "7a148f900e79e260f4d48a27efce3ea89c3ea85dad0a92be9bbe609c26371214"
SRC_URI[chicdk.sha256sum] = "b12e4c9dc94b96a4a334b4b7a8d76b63cb75dcb3f8457c5e659032cf661562f4"
SRC_URI[camxcommon.sha256sum] = "91e78e7e7bbc4fab8784d93fad02e048b59d935fd651f8eb1e5a14c425ee469d"
SRC_URI[camxtest.sha256sum] = "bd88a8cd98df41011ce5300eabd4f78b6353078d52d6df2783a9cf82e8528239"

DEPENDS += "opencv4 userspace-resource-manager"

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
