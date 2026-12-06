# Configurations and variables for QCS8300 SoC family.

SOC_FAMILY = "qcs8300"
require conf/machine/include/qcom-base.inc
require conf/machine/include/qcom-common.inc

DEFAULTTUNE = "armv8-2a-crypto"
require conf/machine/include/arm/arch-armv8-2a.inc

# Disable PAuth via cmdline to allow all cores to boot with KVM.
# More details at https://lore.kernel.org/all/3fcf6614-ee83-4a06-9024-83573b2e642e@quicinc.com/
KERNEL_CMDLINE_EXTRA:append = " arm64.nopauth"

MACHINE_ESSENTIAL_EXTRA_RRECOMMENDS += " \
    packagegroup-qcom-boot-essential \
    packagegroup-machine-essential-qcom-qcs8300-soc \
"

MACHINE_EXTRA_RRECOMMENDS += " \
    packagegroup-qcom-boot-additional \
    ${@bb.utils.contains('BBFILE_COLLECTIONS', 'openembedded-layer', 'qcom-rtss-can', '', d)} \
    qcom-rtss-mailbox-dlkm \
    qcom-rtss-mailbox-umd-bin \
"

QCOM_FIRMWARE_SIGN_SECPROFILE ?= "monaco_security_profile.xml"

# QUP SE firmware U-Boot loads from the qupfw partitions.
QCOM_QUP_FIRMWARE ?= "qcom/qcs8300/qupv3fw.elf"
