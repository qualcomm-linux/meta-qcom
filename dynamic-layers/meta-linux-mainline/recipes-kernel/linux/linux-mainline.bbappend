# Share the patches and configs carried for linux-yocto-dev
FILESEXTRAPATHS:prepend:qcom := "${LAYERDIR_qcom}/recipes-kernel/linux/linux-yocto-dev:"

SRC_URI:append:qcom = " \
    file://workarounds/0001-QCLINUX-arm64-dts-qcom-qcm6490-disable-sdhc1-for-ufs.patch \
    file://workarounds/0001-PENDING-arm64-dts-qcom-Remove-voltage-vote-support-f.patch \
    file://hamoa-iot-evk-dts/0001-arm64-dts-qcom-hamoa-iot-evk-camera-imx577-Add-DT-ov.patch \
    file://configs/qcom.cfg \
"

KBUILD_DEFCONFIG:qcom ?= "defconfig"
KBUILD_DEFCONFIG:qcom-armv7a = "qcom_defconfig"

do_install:append:qcom() {
	sed -i 's:${TMPDIR}::g' ${B}/drivers/gpu/drm/msm/generated/*
}
