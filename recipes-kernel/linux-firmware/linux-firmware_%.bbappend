FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

# use latest version of linux-firmware from the lts-linux-firmware-mixin layer
DEFAULT_PREFERENCE:layer-lts-linux-firmware-mixin:qcom = "1"

# To make the layer pass yocto-check-layer only inherit update-alternatives when building for qualcomm
ALTERNATIVES_CLASS = ""
ALTERNATIVES_CLASS:qcom = "update-alternatives"

inherit_defer ${ALTERNATIVES_CLASS}

# firmware-ath6kl provides updated bdata.bin, which can not be accepted into main linux-firmware repo
ALTERNATIVE:${PN}-ath6k:qcom = "ar6004-hw13-bdata"
ALTERNATIVE_LINK_NAME[ar6004-hw13-bdata] = "${nonarch_base_libdir}/firmware/ath6k/AR6004/hw1.3/bdata.bin${@fw_compr_file_suffix(d)}"

# linux-firmware.git backports, applied only on top of the release they target
LINUX_FIRMWARE_BACKPORTS_PV = ""
LINUX_FIRMWARE_BACKPORTS_PV:qcom = "20261124"
LINUX_FIRMWARE_BACKPORTS_WHENCE_CHKSUM = "c34f5af30e456969571e706c2dec384b"
LINUX_FIRMWARE_BACKPORTS = " \
    file://0001-qcom-Update-qdsp6sw-firmware-for-shikra-platform.patch \
    file://0001-ath10k-WCN3990-hw1.0-update-shikra-wlanmdsp.mbn-to-W.patch \
"

python () {
    if d.getVar('PV') != d.getVar('LINUX_FIRMWARE_BACKPORTS_PV'):
        return
    d.setVar('PATCHTOOL', 'git')
    d.appendVar('SRC_URI', d.getVar('LINUX_FIRMWARE_BACKPORTS'))
    d.setVar('WHENCE_CHKSUM', d.getVar('LINUX_FIRMWARE_BACKPORTS_WHENCE_CHKSUM'))
}
