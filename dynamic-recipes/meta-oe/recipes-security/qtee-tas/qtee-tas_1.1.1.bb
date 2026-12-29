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

# The TAs fetched by SRC_URI are prebuilt binaries, not sources to be
# configured or compiled; so skip both the steps.
do_configure[noexec] = True
do_compile[noexec] = True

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

# The TAs are prebuilt binaries for the TEE's own architecture, which does
# not match MACHINE_ARCH on a recipe that inherits allarch; skip the arch QA
# check that would otherwise flag them.
INSANE_SKIP = "arch"

# minkipc used to package these same TAs in its -ta subpackage; tell the
# package manager the qtee-tas-<soc> packages now own those files so
# upgrades from an installed minkipc-ta are handled instead of conflicting.
RREPLACES:${PN}-glymur = "minkipc-ta"
RREPLACES:${PN}-hamoa = "minkipc-ta"
RREPLACES:${PN}-kaanapali = "minkipc-ta"
RREPLACES:${PN}-mahua = "minkipc-ta"
RREPLACES:${PN}-nord = "minkipc-ta"
RREPLACES:${PN}-purwa = "minkipc-ta"
RREPLACES:${PN}-qcm2290 = "minkipc-ta"
RREPLACES:${PN}-qcm6490 = "minkipc-ta"
RREPLACES:${PN}-qcs615 = "minkipc-ta"
RREPLACES:${PN}-qcs8300 = "minkipc-ta"
RREPLACES:${PN}-qcs9100 = "minkipc-ta"
RREPLACES:${PN}-shikra = "minkipc-ta"
RREPLACES:${PN}-sm8750 = "minkipc-ta"

RCONFLICTS:${PN}-glymur = "minkipc-ta"
RCONFLICTS:${PN}-hamoa = "minkipc-ta"
RCONFLICTS:${PN}-kaanapali = "minkipc-ta"
RCONFLICTS:${PN}-mahua = "minkipc-ta"
RCONFLICTS:${PN}-nord = "minkipc-ta"
RCONFLICTS:${PN}-purwa = "minkipc-ta"
RCONFLICTS:${PN}-qcm2290 = "minkipc-ta"
RCONFLICTS:${PN}-qcm6490 = "minkipc-ta"
RCONFLICTS:${PN}-qcs615 = "minkipc-ta"
RCONFLICTS:${PN}-qcs8300 = "minkipc-ta"
RCONFLICTS:${PN}-qcs9100 = "minkipc-ta"
RCONFLICTS:${PN}-shikra = "minkipc-ta"
RCONFLICTS:${PN}-sm8750 = "minkipc-ta"

# These pkgs are empty and when present will be pulled into SDK
# by default and cause license conflits, so don't generate them.
PACKAGES:remove = "${PN}-dbg"
PACKAGES:remove = "${PN}-dev"
PACKAGES:remove = "${PN}-staticdev"
