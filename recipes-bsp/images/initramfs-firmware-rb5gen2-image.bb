DESCRIPTION = "Tiny ramdisk image for rb5gen2 with devices firmware files"

PACKAGE_INSTALL += " \
    packagegroup-rb5gen2-firmware \
"

BAD_RECOMMENDATIONS = " \
"

require initramfs-firmware-image.inc
