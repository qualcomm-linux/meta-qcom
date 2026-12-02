DESCRIPTION = "Tiny ramdisk image with Hawi MTP firmware files"

PACKAGE_INSTALL += " \
    packagegroup-hawi-mtp-firmware \
"

require initramfs-firmware-image.inc
