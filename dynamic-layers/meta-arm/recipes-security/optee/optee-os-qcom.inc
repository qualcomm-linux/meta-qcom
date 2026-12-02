require recipes-security/optee/optee-os.inc

DEPENDS += "dtc-native"

# Supported OP-TEE OS releases, each pinned to a tag and its commit. The build
# picks one with OPTEE_QCOM_VERSION (see ci/optee-qcom-<version>.yml); to add a
# release, add its two lines below.
OPTEE_QCOM_VERSION ?= "4.11"

OPTEE_QCOM_TAGS[4.11] = "qcom-next-4.11-20261116"
OPTEE_QCOM_REVS[4.11] = "7fb170405a6958c03b77a887bfb3b14192624ca0"
OPTEE_QCOM_TAGS[4.10] = "qcom-next-4.10-20261022"
OPTEE_QCOM_REVS[4.10] = "9d53a1c6721841e96ed8926af14d4a2dc147c382"

def optee_qcom_pin(d, var):
    ver = d.getVar('OPTEE_QCOM_VERSION')
    val = d.getVarFlag(var, ver)
    if not val:
        bb.fatal('OPTEE_QCOM_VERSION "%s" is not a supported OP-TEE release' % ver)
    return val

OPTEE_QCOM_TAG = "${@optee_qcom_pin(d, 'OPTEE_QCOM_TAGS')}"
PV = "${OPTEE_QCOM_VERSION}.0-qcom-${@d.getVar('OPTEE_QCOM_TAG').rsplit('-', 1)[1]}+git"
SRC_TAG = "tag=${OPTEE_QCOM_TAG}"

SRC_URI = "git://github.com/qualcomm-linux/optee_os.git;protocol=https;name=optee;nobranch=1;${SRC_TAG}"
SRCREV_optee = "${@optee_qcom_pin(d, 'OPTEE_QCOM_REVS')}"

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
