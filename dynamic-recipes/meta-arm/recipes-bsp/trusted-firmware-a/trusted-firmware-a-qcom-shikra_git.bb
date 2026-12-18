require trusted-firmware-a-qcom.inc

DEPENDS += "optee-os-qcom-shikra"

TFA_PLATFORM = "shikra_evk"
FIP_ELF_ADDR = "0x87980000"

# Run the SPMC at EL3 and build the OP-TEE partition manifest for the SPL FIT.
TFA_SPD = "spmd"
TFA_SPMD_SPM_AT_SEL2 = "0"
EXTRA_OEMAKE += "SPMC_AT_EL3=1"
TFA_BUILD_TARGET:append = " dtbs"
TFA_INSTALL_TARGET:append = " shikra_tos_fw_manifest"
