SUMMARY = "Qualcomm RTSS Mailbox userspace middleware and tools"
DESCRIPTION = "Userspace middleware libraries and utilities for RTSS mailbox \
IPC communication between APSS and RTSS."
HOMEPAGE = "https://github.com/qualcomm-linux/rtss-mailbox-umd"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=223037c4be0bfc6cf757035432adf983"

SRC_URI = "git://github.com/qualcomm-linux/rtss-mailbox-umd.git;branch=rtss-mailbox-usr.le.0.0;protocol=https;tag=v${PV}"
SRCREV = "6891b0e255cdb8a4d05b4731f8fe2c91e23f9084"

inherit cmake lib_package

DEPENDS = "qcom-rtss-mailbox-uapi-headers glib-2.0"

RRECOMMENDS:${PN} += "kernel-module-rtss-mailbox"
