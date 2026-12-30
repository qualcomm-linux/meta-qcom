require recipes-security/optee/optee-os.inc
require optee-qcom.inc

DEPENDS += "dtc-native"

PV = "4.11.0-qcom-20261211+g0ed4e2d+git"

SRC_TAG = "tag=qcom-next-4.11+g0ed4e2d-20261211"
SRC_URI = "git://github.com/qualcomm-linux/optee_os.git;protocol=https;name=optee;nobranch=1;${SRC_TAG}"
SRCREV_optee = "2166313e8d4540a9fe1745272d37073ab6c14eee"

# Enable PKCS#11 TA as part of the OP-TEE build
EXTRA_OEMAKE:append = " CFG_PKCS11_TA=y"

# Keep Shikra TZDRAM within the reserved-memory and XPU ranges.
EXTRA_OEMAKE:append:shikra = " CFG_TEE_RAM_VA_SIZE=0x00200000"
