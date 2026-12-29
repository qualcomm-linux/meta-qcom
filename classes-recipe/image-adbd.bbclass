#
# Copyright (c) 2024 Linaro
# Copyright (c) 2024-2025 Qualcomm Innovation Center, Inc.
#
# SPDX-License-Identifier: MIT

# This class can install adbd into the target image when meta-oe is available.
# The adbd daemon is disabled unless IMAGE_FEATURES contains the 'enable-adbd'
# Also one can disable adbd by removing /etc/usb-debugging-enabled from rootfs manually.

IMAGE_FEATURES[validitems] += "enable-adbd"

PACKAGE_INSTALL:append = " ${@bb.utils.have_layer("meta-oe", d, "android-tools-adbd android-tools-adbd-cmdline", "")}"

enable_adbd_at_boot () {
    touch ${IMAGE_ROOTFS}/etc/usb-debugging-enabled
}

ROOTFS_POSTPROCESS_COMMAND += "${@bb.utils.contains('IMAGE_FEATURES', [ 'enable-adbd' ], 'enable_adbd_at_boot', '',d)}"

addtask oelayer_check before do_build
do_oelayer_check[nostamp] = True
python do_oelayer_check() {
    if not bb.utils.have_layer('meta-oe', d):
        bb.warn("'image-adbd' is inherited but the meta-openembedded layer"
                " is not included in bblayers. ADBD may not work as expected.")
}

