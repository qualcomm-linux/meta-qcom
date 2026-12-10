require trusted-firmware-a-qcom.inc

COMPATIBLE_MACHINE = "(qcs9100)"

DEPENDS += "optee-os-qcom-lemans"

TFA_PLATFORM = "lemans_evk"
FIP_ELF_ADDR = "0xaf000000"
