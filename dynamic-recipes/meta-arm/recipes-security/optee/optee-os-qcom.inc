require recipes-security/optee/optee-os.inc
require optee-qcom.inc

DEPENDS += "dtc-native"

# Enable PKCS#11 TA as part of the OP-TEE build
EXTRA_OEMAKE:append = " CFG_PKCS11_TA=y"

# Keep Shikra TZDRAM within the reserved-memory and XPU ranges.
EXTRA_OEMAKE:append:shikra = " CFG_TEE_RAM_VA_SIZE=0x00200000"

# Copy of do_deploy from meta-arm until we get it fixed to support configurable deploy dir
do_deploy() {
    install -d ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}
    install -m 644 ${D}${nonarch_base_libdir}/firmware/* ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}

    install -d ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}/ta
    install -m 644 ${B}/ta/*/*.elf ${DEPLOYDIR}/${MLPREFIX}${OPTEE_DEPLOY}/ta
}
