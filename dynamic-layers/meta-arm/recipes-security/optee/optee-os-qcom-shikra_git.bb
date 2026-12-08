require optee-os-qcom.inc

OPTEEMACHINE = "qcom-shikra"

# Run with the TF-A EL3 SPMC and match the Shikra memory layout.
EXTRA_OEMAKE:append = " CFG_CORE_EL3_SPMC=y CFG_TZDRAM_START=0xa1600000 CFG_TEE_RAM_VA_SIZE=0x00200000"

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(qcom)"

OPTEE_DEPLOY = "optee-shikra"
