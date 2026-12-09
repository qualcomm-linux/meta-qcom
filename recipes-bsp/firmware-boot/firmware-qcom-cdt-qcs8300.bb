DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm QCS8300 platform"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/ride-sx.zip;downloadfilename=cdt-qcs8300-ride-sx_${PV}.zip;name=qcs8300-ride-sx \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-pro-sku.zip;downloadfilename=cdt-iq8275-evk-pro-sku_${PV}.zip;name=cdt-iq8275-evk-pro-sku \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk.zip;downloadfilename=cdt-iq8275-evk_${PV}.zip;name=cdt-iq8275-evk \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-draco_kobra_x2_v1.zip;downloadfilename=cdt-iq8275-evk-draco-kobra-x2_v1_${PV}.zip;name=cdt-iq8275-evk-draco-kobra-x2 \
    https://${CDT_ARTIFACTORY}/QCS8300/cdt/qcs8275-iq-8275-evk-draco_kobra_x4_v1.zip;downloadfilename=cdt-iq8275-evk-draco-kobra-x4_v1_${PV}.zip;name=cdt-iq8275-evk-draco-kobra-x4 \
    "
SRC_URI[qcs8300-ride-sx.sha256sum] = "d7fc667372b28383a36d586333097d84b9d9c104f4dd1845d33904e2d6b39f80"
SRC_URI[cdt-iq8275-evk-pro-sku.sha256sum] = "cbe2009c8ef7dbacd716141bf01b8e1b26788c4a4f3145e60fe3b4a6b3aabc04"
SRC_URI[cdt-iq8275-evk.sha256sum] = "070a61e6442316234b72af203c03a2cab82a1a5b8822f0af0d3fcca294ffda55"
SRC_URI[cdt-iq8275-evk-draco-kobra-x2.sha256sum] = "0e694f9d1367cead319cc8a1c97f287a5043a0e498fed7af464cad244ef160a0"
SRC_URI[cdt-iq8275-evk-draco-kobra-x4.sha256sum] = "6d0bffd872bfe5f7cbe2c63460f8cf3430c77c0482c76a47b7fa5374bf6cbb38"

QCOM_CDT_SUBDIR = "qcs8300"

include firmware-qcom-cdt-common.inc
