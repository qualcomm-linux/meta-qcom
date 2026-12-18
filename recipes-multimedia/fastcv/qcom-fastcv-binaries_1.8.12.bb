SUMMARY = "Optimized Qualcomm FastCV library for Image Processing and Computer Vision"
DESCRIPTION = "Qualcomm FastCV userspace library supporting Image Processing and Computer Vision applications"
LICENSE = "LicenseRef-LICENSE.qcom-2"
LIC_FILES_CHKSUM = "file://${UNPACKDIR}/usr/share/doc/${PN}/NOLOGINBINARYLICENSEQTI.pdf;md5=4ceffe94cb40cdce6d2f4fb93cc063d1 \
                    file://${UNPACKDIR}/usr/share/doc/${PN}/NOTICE;md5=4b722aa0574e24873e07b94e40b92e4d "

PBT_BUILD_DATE = "261117"
BRANCH = "wrynose"
ARTIFACTORY_URL = "https://softwarecenter.qualcomm.com/nexus/generic/software/chip/component/computervision-fastcv.qclinux.0.1/${PBT_BUILD_DATE}/prebuilt_yocto_${BRANCH}"
PBT_ARCH = "armv8a"

SRC_URI = "${ARTIFACTORY_URL}/${BPN}_${PV}_${BRANCH}_${PBT_ARCH}.tar.gz"
SRC_URI[sha256sum] = "2ebb17e7ead752abdca784e5c998a3ccf708ddee865eabe44f8b6dcefd5ee44f"
S = "${UNPACKDIR}"

DEPENDS += "glib-2.0 fastrpc"

# This package is currently only used and tested on ARMv8 (aarch64) machines.
# Therefore, builds for other architectures are not necessary and are explicitly excluded.
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

do_install() {
    install -d ${D}${bindir}/
    install -d ${D}${libdir}/pkgconfig
    install -d ${D}${datadir}/doc/${PN}
    install -d ${D}${includedir}/fastcv
    install -d ${D}${datadir}/qcom/eliza/Qualcomm/Eliza-MTP/dsp/cdsp
    install -d ${D}${datadir}/qcom/glymur/Qualcomm/Glymur-CRD/dsp/cdsp
    install -d ${D}${datadir}/qcom/hawi/Qualcomm/Hawi-MTP/dsp/cdsp
    install -d ${D}${datadir}/qcom/kaanapali/Qualcomm/Kaanapali-MTP/dsp/cdsp
    install -d ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride/dsp/cdsp
    install -d ${D}${datadir}/qcom/qcm6490/Thundercomm/RB3gen2/dsp/cdsp
    install -d ${D}${datadir}/qcom/qcs615/Qualcomm/QCS615-RIDE/dsp/cdsp
    install -d ${D}${datadir}/qcom/qcs8300/Qualcomm/QCS8300-RIDE/dsp/cdsp
    install -d ${D}${datadir}/qcom/sa8775p/Qualcomm/SA8775P-RIDE/dsp/cdsp
    install -d ${D}${datadir}/qcom/shikra/Qualcomm/Shikra-CQS-EVK/dsp/cdsp
    install -d ${D}${datadir}/qcom/qcs8550/Qualcomm/QCS8550/dsp/cdsp
    install -d ${D}${datadir}/qcom/sm8750/Qualcomm/SM8750-MTP/dsp/cdsp
    install -d ${D}${datadir}/qcom/x1e80100/Qualcomm/Hamoa-IoT-EVK/dsp/cdsp

    install -m 0755 ${S}/usr/lib/libfastcvopt.so.1.8.0 ${D}${libdir}
    install -m 0755 ${S}/usr/lib/libfastcvdsp_stub.so.1.8.0 ${D}${libdir}
    cp -d ${S}/usr/lib/libfastcvopt.so.1 ${D}${libdir}
    cp -d ${S}/usr/lib/libfastcvopt.so ${D}${libdir}
    cp -d ${S}/usr/lib/libfastcvdsp_stub.so.1 ${D}${libdir}
    cp -d ${S}/usr/lib/libfastcvdsp_stub.so ${D}${libdir}

    install -m 0644 ${S}/usr/lib/pkgconfig/qcom-fastcv-binaries.pc ${D}${libdir}/pkgconfig/
    install -m 0644 ${S}/usr/share/doc/${PN}/NOTICE ${D}${datadir}/doc/${PN}
    install -m 0644 ${S}/usr/share/doc/${PN}/NOLOGINBINARYLICENSEQTI.pdf ${D}${datadir}/doc/${PN}
    install -m 0644 ${S}/usr/include/fastcv/fastcv.h ${D}${includedir}/fastcv/
    install -m 0644 ${S}/usr/include/fastcv/fastcvExt.h ${D}${includedir}/fastcv/

    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v65/TALOS_MOOREA/*.so ${D}${datadir}/qcom/qcs615/Qualcomm/QCS615-RIDE/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v66/SHIKRA/*.so ${D}${datadir}/qcom/shikra/Qualcomm/Shikra-CQS-EVK/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v68/KODIAK/*.so ${D}${datadir}/qcom/qcm6490/Thundercomm/RB3gen2/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v73/ELIZA/*.so ${D}${datadir}/qcom/eliza/Qualcomm/Eliza-MTP/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v73/HAMOA/*.so ${D}${datadir}/qcom/x1e80100/Qualcomm/Hamoa-IoT-EVK/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v73/LEMANS/*.so ${D}${datadir}/qcom/sa8775p/Qualcomm/SA8775P-RIDE/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v75/MONACO/*.so ${D}${datadir}/qcom/qcs8300/Qualcomm/QCS8300-RIDE/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v69/KAILUA/*.so ${D}${datadir}/qcom/qcs8550/Qualcomm/QCS8550/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v79/PAKALA/*.so ${D}${datadir}/qcom/sm8750/Qualcomm/SM8750-MTP/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v81/KAANAPALI/*.so ${D}${datadir}/qcom/kaanapali/Qualcomm/Kaanapali-MTP/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v81/GLYMUR/*.so ${D}${datadir}/qcom/glymur/Qualcomm/Glymur-CRD/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v81/NORD/*.so ${D}${datadir}/qcom/nord/Qualcomm/SA8797P-Ride/dsp/cdsp
    install -m 0644 ${S}/usr/share/dsp/cdsp/cv/v85/HAWI/*.so ${D}${datadir}/qcom/hawi/Qualcomm/Hawi-MTP/dsp/cdsp

    install -m 0755 ${S}/usr/bin/fastcv_simple_test64 ${D}${bindir}
}

PACKAGE_BEFORE_PN = "${PN}-dsp fastcv-apps"

PACKAGES += "\
    ${PN}-eliza-mtp-dsp \
    ${PN}-glymur-crd-dsp \
    ${PN}-hamoa-iot-evk-dsp \
    ${PN}-hawi-mtp-dsp \
    ${PN}-kaanapali-mtp-dsp \
    ${PN}-maili-mtp-dsp \
    ${PN}-purwa-iot-evk-dsp \
    ${PN}-qcs615-ride-dsp \
    ${PN}-qcs8300-ride-dsp \
    ${PN}-sa8775p-ride-dsp \
    ${PN}-sa8797p-ride-dsp \
    ${PN}-shikra-evk-dsp \
    ${PN}-qcs8550-dsp \
    ${PN}-sm8750-mtp-dsp \
    ${PN}-thundercomm-rb3gen2-dsp \
"

FILES:${PN}-dsp = "${libdir}/libfastcvdsp_stub.so.*"
FILES:fastcv-apps = "${bindir}/fastcv_simple_test64"

RDEPENDS:${PN}-eliza-mtp-dsp = "${PN}-dsp"
RDEPENDS:${PN}-glymur-crd-dsp = "${PN}-dsp"
RDEPENDS:${PN}-hamoa-iot-evk-dsp = "${PN}-dsp"
RDEPENDS:${PN}-hawi-mtp-dsp = "${PN}-dsp"
RDEPENDS:${PN}-kaanapali-mtp-dsp = "${PN}-dsp"
RDEPENDS:${PN}-maili-mtp-dsp = "${PN}-dsp ${PN}-hawi-mtp-dsp"
RDEPENDS:${PN}-purwa-iot-evk-dsp = "${PN}-dsp ${PN}-hamoa-iot-evk-dsp"
RDEPENDS:${PN}-qcs615-ride-dsp = "${PN}-dsp"
RDEPENDS:${PN}-qcs8300-ride-dsp = "${PN}-dsp"
RDEPENDS:${PN}-qcs8550-dsp = "${PN}-dsp"
RDEPENDS:${PN}-sa8775p-ride-dsp = "${PN}-dsp"
RDEPENDS:${PN}-sa8797p-ride-dsp = "${PN}-dsp"
RDEPENDS:${PN}-shikra-evk-dsp = "${PN}-dsp"
RDEPENDS:${PN}-sm8750-mtp-dsp = "${PN}-dsp"
RDEPENDS:${PN}-thundercomm-rb3gen2-dsp = "${PN}-dsp"

SKIP_FILEDEPS:${PN}-sa8797p-ride-dsp = "1"

INSANE_SKIP:${PN}-eliza-mtp-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-glymur-crd-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-hamoa-iot-evk-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-hawi-mtp-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-kaanapali-mtp-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-qcs615-ride-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-qcs8300-ride-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-qcs8550-dsp = "arch libdir"
INSANE_SKIP:${PN}-sa8775p-ride-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-sa8797p-ride-dsp = "arch libdir ldflags file-rdeps"
INSANE_SKIP:${PN}-shikra-evk-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-sm8750-mtp-dsp = "arch ldflags libdir"
INSANE_SKIP:${PN}-thundercomm-rb3gen2-dsp = "arch ldflags libdir"

ALLOW_EMPTY:${PN}-maili-mtp-dsp = "1"
ALLOW_EMPTY:${PN}-purwa-iot-evk-dsp = "1"

FILES:${PN}-eliza-mtp-dsp += "${datadir}/qcom/eliza/Qualcomm/Eliza-MTP/dsp/cdsp"
FILES:${PN}-glymur-crd-dsp += "${datadir}/qcom/glymur/Qualcomm/Glymur-CRD/dsp/cdsp"
FILES:${PN}-hamoa-iot-evk-dsp += "${datadir}/qcom/x1e80100/Qualcomm/Hamoa-IoT-EVK/dsp/cdsp"
FILES:${PN}-hawi-mtp-dsp += "${datadir}/qcom/hawi/Qualcomm/Hawi-MTP/dsp/cdsp"
FILES:${PN}-kaanapali-mtp-dsp += "${datadir}/qcom/kaanapali/Qualcomm/Kaanapali-MTP/dsp/cdsp"
FILES:${PN}-qcs615-ride-dsp += "${datadir}/qcom/qcs615/Qualcomm/QCS615-RIDE/dsp"
FILES:${PN}-qcs8300-ride-dsp += "${datadir}/qcom/qcs8300/Qualcomm/QCS8300-RIDE/dsp"
FILES:${PN}-qcs8550-dsp += "${datadir}/qcom/qcs8550/Qualcomm/QCS8550/dsp"
FILES:${PN}-sa8775p-ride-dsp += "${datadir}/qcom/sa8775p/Qualcomm/SA8775P-RIDE/dsp"
FILES:${PN}-sa8797p-ride-dsp += "${datadir}/qcom/nord/Qualcomm/SA8797P-Ride/dsp/cdsp"
FILES:${PN}-shikra-evk-dsp += "${datadir}/qcom/shikra/Qualcomm/Shikra-CQS-EVK/dsp/cdsp"
FILES:${PN}-sm8750-mtp-dsp += "${datadir}/qcom/sm8750/Qualcomm/SM8750-MTP/dsp/cdsp"
FILES:${PN}-thundercomm-rb3gen2-dsp += "${datadir}/qcom/qcm6490/Thundercomm/RB3gen2/dsp"
