FILESEXTRAPATHS:prepend := "${THISDIR}/linux-qcom:"

SRC_URI += "${@bb.utils.contains('IMAGE_CLASSES', 'dm-verity-img', 'file://dm-verity.cfg', '', d)}"
