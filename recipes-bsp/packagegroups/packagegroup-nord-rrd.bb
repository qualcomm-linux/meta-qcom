SUMMARY = "Packages for the IQ10 RRD platform"

inherit packagegroup

COMPATIBLE_MACHINE = "(qcom)"

PACKAGES = " \
    ${PN}-firmware \
    ${PN}-hexagon-dsp-binaries \
"

RRECOMMENDS:${PN}-firmware = " \
    ${@bb.utils.contains_any('DISTRO_FEATURES', 'opencl opengl vulkan', 'linux-firmware-qcom-adreno-g713 linux-firmware-qcom-adreno-g716 linux-firmware-qcom-nord-adreno', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wifi', 'linux-firmware-ath12k-wcn7850', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'bluetooth', 'linux-firmware-qca-wcn7850', '', d)} \
    camxfirmware-nord \
    linux-firmware-qcom-nord-audio \
    linux-firmware-qcom-nord-compute \
    linux-firmware-qcom-nord-qupv3fw \
    linux-firmware-qcom-nord-soccp \
    linux-firmware-qcom-vpu \
"

RDEPENDS:${PN}-hexagon-dsp-binaries = " \
    hexagon-dsp-binaries-qcom-iq10-rrd-adsp \
    hexagon-dsp-binaries-qcom-iq10-rrd-cdsp \
    hexagon-dsp-binaries-qcom-sa8797p-ride-adsp \
    hexagon-dsp-binaries-qcom-sa8797p-ride-cdsp \
"
