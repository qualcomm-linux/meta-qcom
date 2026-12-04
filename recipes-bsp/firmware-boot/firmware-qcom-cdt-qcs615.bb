DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm QCS615 platform"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/QCS615/cdt/EVK_SA6150P.zip;downloadfilename=cdt-iq-615-evk_${PV}.zip;name=iq-615-evk \
    "
SRC_URI[iq-615-evk.sha256sum] = "e8ea707a27090e4338c709cabdad46159c06cd91e7c2fc5348f5d98db7bbb802"

QCOM_CDT_SUBDIR = "qcs615"

include firmware-qcom-cdt-common.inc
