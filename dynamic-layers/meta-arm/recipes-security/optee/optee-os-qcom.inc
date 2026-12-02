require recipes-security/optee/optee-os.inc

DEPENDS += "dtc-native"

# Upstream OP-TEE has no long-term releases, so the release is the qcom-next
# commit chosen as the cut-off, pinned by tag and commit. These are the defaults;
# ci/<version>.0-qcom-<date>.yml overrides them to select another release.
# PV is <version>+g<commit>, with the version taken from the tag.
OPTEE_QCOM_TAGS ?= "qcom-next-4.11-20261119"
OPTEE_QCOM_REVS ?= "e7510c9199ebbb8d2949204f57c0f8103f688129"

PV = "${@d.getVar('OPTEE_QCOM_TAGS').split('-')[2]}+g${@d.getVar('OPTEE_QCOM_REVS')[:12]}"
SRC_TAG = "tag=${OPTEE_QCOM_TAGS}"

SRC_URI = "git://github.com/qualcomm-linux/optee_os.git;protocol=https;name=optee;nobranch=1;${SRC_TAG}"
SRCREV_optee = "${OPTEE_QCOM_REVS}"

# Enable PKCS#11 TA as part of the OP-TEE build
EXTRA_OEMAKE:append = " CFG_PKCS11_TA=y"

# Copy of do_deploy from meta-arm until we get it fixed to support configurable deploy dir
OPTEE_DEPLOY ?= "optee"
do_deploy() {
    install -d ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}
    install -m 644 ${D}${nonarch_base_libdir}/firmware/* ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}

    install -d ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}/ta
    install -m 644 ${B}/ta/*/*.elf ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}/ta
}
