SUMMARY = "Qualcomm RTSS Mailbox userspace middleware and tools"
DESCRIPTION = "Userspace middleware libraries and utilities for RTSS mailbox \
IPC communication between APSS and RTSS."
HOMEPAGE = "https://github.com/qualcomm-linux/rtss-mailbox-umd"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=223037c4be0bfc6cf757035432adf983"

SRC_URI = "git://github.com/qualcomm-linux/rtss-mailbox-umd.git;branch=rtss-mailbox-usr.le.0.0;protocol=https;tag=v${PV}"
SRCREV = "e8d2e91d63bfc9075665991a899b72c8c6f051b0"

inherit cmake lib_package

DEPENDS = "qcom-rtss-mailbox-uapi-headers glib-2.0"

RRECOMMENDS:${PN} += "kernel-module-rtss-mailbox"
