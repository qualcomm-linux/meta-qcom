DESCRIPTION = "Tiny ramdisk image with RB2 devices firmware files"

PACKAGE_INSTALL += " \
    packagegroup-rb2-firmware \
"

require initramfs-firmware-image.inc
