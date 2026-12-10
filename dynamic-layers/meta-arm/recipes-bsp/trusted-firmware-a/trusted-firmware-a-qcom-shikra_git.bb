require trusted-firmware-a-qcom.inc

COMPATIBLE_MACHINE = "(shikra)"

DEPENDS += "optee-os-qcom-shikra"

TFA_PLATFORM = "shikra_evk"
FIP_ELF_ADDR = "0x87980000"
