require optee-os-qcom.inc

OPTEEMACHINE = "qcom-nord"

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(qcom)"

OPTEE_DEPLOY = "optee-nord"

# Run as the S-EL1 FF-A partition of the TF-A EL3 SPMC.
EXTRA_OEMAKE:append = " CFG_SECURE_PARTITION=n CFG_CORE_EL3_SPMC=y"
