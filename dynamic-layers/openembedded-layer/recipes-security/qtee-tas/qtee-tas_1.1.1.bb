SUMMARY = "Qualcomm TEE Trusted Applications"
DESCRIPTION = "Hosts Qualcomm Trusted Execution Environment supported Trusted Applications."

HOMEPAGE = "https://github.com/qualcomm/qtee-tas.git"
SECTION = "devel"

LICENSE = "LicenseRef-LICENSE.qcom-2 AND Apache-2.0 AND BSD-2-Clause AND BSD-3-Clause AND BSL-1.0"

LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=2b1366ebba1ebd9ae25ad19626bbca93 \
                    file://NO.LOGIN.BINARY.LICENSE.QTI.txt;md5=21f18af8f254c0e2499602af672b67c0 \
                    file://NOTICE;md5=2eb26a6218a4f02fecdeefc48873a49d"

SRC_URI = "git://github.com/qualcomm/qtee-tas.git;branch=main;protocol=https;tag=v${PV}"

SRCREV = "364f0fa1f778939037d9e64d265818731f737e7a"

inherit allarch

do_install() {
       install -d ${D}${nonarch_base_libdir}/qtee-tas/
       cp -R ${S}/ta/* ${D}${nonarch_base_libdir}/qtee-tas/
}

PACKAGE_BEFORE_PN += " \
    ${PN}-glymur \
    ${PN}-hamoa \
    ${PN}-kaanapali \
    ${PN}-mahua \
    ${PN}-nord \
    ${PN}-purwa \
    ${PN}-qcm2290 \
    ${PN}-qcm6490 \
    ${PN}-qcs615 \
    ${PN}-qcs8300 \
    ${PN}-qcs9100 \
    ${PN}-shikra \
    ${PN}-sm8750 \
"

FILES:${PN}-glymur = "${nonarch_base_libdir}/qtee-tas/glymur"
FILES:${PN}-hamoa = "${nonarch_base_libdir}/qtee-tas/x1e80100"
FILES:${PN}-kaanapali = "${nonarch_base_libdir}/qtee-tas/kaanapali"
FILES:${PN}-mahua = "${nonarch_base_libdir}/qtee-tas/mahua"
FILES:${PN}-nord = "${nonarch_base_libdir}/qtee-tas/nord"
FILES:${PN}-purwa = "${nonarch_base_libdir}/qtee-tas/x1p42100"
FILES:${PN}-qcm2290 = "${nonarch_base_libdir}/qtee-tas/qcm2290"
FILES:${PN}-qcm6490 = "${nonarch_base_libdir}/qtee-tas/qcm6490"
FILES:${PN}-qcs615 = "${nonarch_base_libdir}/qtee-tas/qcs615"
FILES:${PN}-qcs8300 = "${nonarch_base_libdir}/qtee-tas/qcs8300"
FILES:${PN}-qcs9100 = "${nonarch_base_libdir}/qtee-tas/qcs9100"
FILES:${PN}-shikra = "${nonarch_base_libdir}/qtee-tas/shikra"
FILES:${PN}-sm8750 = "${nonarch_base_libdir}/qtee-tas/sm8750"

INSANE_SKIP:${PN}-glymur += "arch"
INSANE_SKIP:${PN}-hamoa += "arch"
INSANE_SKIP:${PN}-kaanapali += "arch"
INSANE_SKIP:${PN}-mahua += "arch"
INSANE_SKIP:${PN}-nord += "arch"
INSANE_SKIP:${PN}-purwa += "arch"
INSANE_SKIP:${PN}-qcm2290 += "arch"
INSANE_SKIP:${PN}-qcm6490 += "arch"
INSANE_SKIP:${PN}-qcs615 += "arch"
INSANE_SKIP:${PN}-qcs8300 += "arch"
INSANE_SKIP:${PN}-qcs9100 += "arch"
INSANE_SKIP:${PN}-shikra += "arch"
INSANE_SKIP:${PN}-sm8750 += "arch"

# These pkgs are empty and when present will be pulled into SDK
# by default and cause license conflits, so don't generate them.
PACKAGES:remove = "${PN}-dbg"
PACKAGES:remove = "${PN}-dev"
PACKAGES:remove = "${PN}-staticdev"
