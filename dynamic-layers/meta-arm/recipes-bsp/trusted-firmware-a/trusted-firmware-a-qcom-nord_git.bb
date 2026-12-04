require trusted-firmware-a-qcom.inc

COMPATIBLE_MACHINE = "(nord)"

DEPENDS += "optee-os-qcom-nord"

TFA_PLATFORM = "nord"
FIP_ELF_ADDR = "0xaf000000"

# Run the SPMC at EL3 with OP-TEE as its S-EL1 FF-A partition, and build the
# partition manifest (dtbs) the SPL loads as the tos_fdt FIT image.
TFA_SPD = "spmd"
TFA_SPMD_SPM_AT_SEL2 = "0"
EXTRA_OEMAKE += "SPMC_AT_EL3=1"
TFA_BUILD_TARGET:append = " dtbs"
TFA_INSTALL_TARGET:append = " nord_tos_fw_manifest"
