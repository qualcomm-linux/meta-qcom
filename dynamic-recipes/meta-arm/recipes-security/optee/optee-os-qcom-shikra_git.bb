require optee-os-qcom.inc

OPTEEMACHINE = "qcom-shikra"

# Keep Shikra TZDRAM within the reserved-memory and XPU ranges.
EXTRA_OEMAKE:append = " CFG_TEE_RAM_VA_SIZE=0x00200000"

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(qcom)"

OPTEE_DEPLOY = "optee-shikra"
