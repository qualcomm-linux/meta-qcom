DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm QCS8300 platform"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/ride-sx.zip;downloadfilename=cdt-qcs8300-ride-sx_${PV}.zip;name=qcs8300-ride-sx \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-pro-sku.zip;downloadfilename=cdt-iq8275-evk-pro-sku_${PV}.zip;name=cdt-iq8275-evk-pro-sku \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk.zip;downloadfilename=cdt-iq8275-evk_${PV}.zip;name=cdt-iq8275-evk \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-draco_kobra_x2.zip;downloadfilename=cdt-iq8275-evk-draco-kobra-x2_${PV}.zip;name=cdt-iq8275-evk-draco-kobra-x2 \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-draco_kobra_x4.zip;downloadfilename=cdt-iq8275-evk-draco-kobra-x4_${PV}.zip;name=cdt-iq8275-evk-draco-kobra-x4 \
    "
SRC_URI[qcs8300-ride-sx.sha256sum] = "d7fc667372b28383a36d586333097d84b9d9c104f4dd1845d33904e2d6b39f80"
SRC_URI[cdt-iq8275-evk-pro-sku.sha256sum] = "cbe2009c8ef7dbacd716141bf01b8e1b26788c4a4f3145e60fe3b4a6b3aabc04"
SRC_URI[cdt-iq8275-evk.sha256sum] = "070a61e6442316234b72af203c03a2cab82a1a5b8822f0af0d3fcca294ffda55"
SRC_URI[cdt-iq8275-evk-draco-kobra-x2.sha256sum] = "3ecd5a17060b281b447fd5b783725dca32bd2e274d676197349b16be60fa7a47"
SRC_URI[cdt-iq8275-evk-draco-kobra-x4.sha256sum] = "5db9762512a0dcb067063ef0bb1d6c5e2e23b58029bf3a7a95713beeb5097eb4"

QCOM_CDT_SUBDIR = "qcs8300"

include firmware-qcom-cdt-common.inc
