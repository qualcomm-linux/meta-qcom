PLATFORM = "nord"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "e4bf11e091014f89f4cdc1371e08a9fbb6611acc8c637693481505ba85fcb770"
SRC_URI[camx.sha256sum] = "7a148f900e79e260f4d48a27efce3ea89c3ea85dad0a92be9bbe609c26371214"
SRC_URI[chicdk.sha256sum] = "b12e4c9dc94b96a4a334b4b7a8d76b63cb75dcb3f8457c5e659032cf661562f4"
SRC_URI[camxcommon.sha256sum] = "91e78e7e7bbc4fab8784d93fad02e048b59d935fd651f8eb1e5a14c425ee469d"
SRC_URI[camxtest.sha256sum] = "bd88a8cd98df41011ce5300eabd4f78b6353078d52d6df2783a9cf82e8528239"

DEPENDS += "opencv4 userspace-resource-manager"

CAMXLIB_SKEL_SOCS = "nord"
require camxlib-skel.inc

do_install:append() {
    # Workaround: the prebuilt camxlib-nord tarball still installs
    # libbitml_nsp_73na_skel.so under the legacy *-Embedded path.
    # Relocate it to the path fastrpc expects until the prebuilt is rebuilt.
    install -d ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride/dsp/cdsp
    mv ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride-Embedded/dsp/cdsp/libbitml_nsp_73na_skel.so \
        ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride/dsp/cdsp/
    rmdir ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride-Embedded/dsp/cdsp \
          ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride-Embedded/dsp \
          ${D}${HEXAGON_DSP_DIR}/nord/Qualcomm/SA8797P-Ride-Embedded
}
