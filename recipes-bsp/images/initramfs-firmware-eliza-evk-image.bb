DESCRIPTION = "Tiny ramdisk image with Eliza EVK firmware files"

PACKAGE_INSTALL += " \
    packagegroup-eliza-evk-firmware \
"

require initramfs-firmware-image.inc
