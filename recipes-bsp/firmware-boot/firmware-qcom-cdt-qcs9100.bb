DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm QCS9100 platform"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/QCS9100/cdt/rb8_core_kit.zip;downloadfilename=cdt-qcs9100-rb8-core-kit_${PV}.zip;name=qcs9100-rb8-ck \
    https://${CDT_ARTIFACTORY}/QCS9100/cdt/qcs9075-iq-9075-evk-draco_v2.zip;downloadfilename=cdt-iq-9075-evk-draco_v2_${PV}.zip;name=cdt-iq-9075-evk-draco \
    "
SRC_URI[qcs9100-rb8-ck.sha256sum] = "a252244f800d7c9e15883e12935af4113f9f2ecba6490e46cd9b943169f15bfa"
SRC_URI[cdt-iq-9075-evk-draco.sha256sum] = "7b1c84c0a73767ad58a440eaaefc878e06d2fbe178941a0f2895c14e0b8aed5f"

QCOM_CDT_SUBDIR = "qcs9100"

include firmware-qcom-cdt-common.inc
