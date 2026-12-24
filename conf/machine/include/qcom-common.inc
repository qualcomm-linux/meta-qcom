require conf/machine/include/soc-family.inc
MACHINEOVERRIDES =. "qcom:"

require conf/machine/include/qcom-common-binary.inc
require conf/machine/include/qcom-u-boot-common.inc

# Set a default set of MACHINE_FEATURES, indivudual MACHINEs can append it
MACHINE_FEATURES = "alsa bluetooth pci usbgadget usbhost wifi"

QCOM_UEFI_BOOT ??= "${@bb.utils.contains('TUNE_FEATURES', 'aarch64', '1', '0', d)}"
MACHINE_FEATURES += "${@'efi vfat' if bb.utils.to_boolean(d.getVar('QCOM_UEFI_BOOT')) else ''}"

XSERVER_OPENGL ?= " \
    xf86-video-modesetting \
    xserver-xorg-extension-glx \
"

XSERVER ?= " \
    xserver-xorg \
    xserver-xorg-module-libint10 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', '${XSERVER_OPENGL}', 'xf86-video-fbdev', d)} \
    xf86-input-evdev \
"

PREFERRED_PROVIDER_virtual/kernel ??= "linux-yocto"

VIRTUAL-RUNTIME_qcom-capsule-firmware ?= ""
MACHINE_EXTRA_RRECOMMENDS += "${VIRTUAL-RUNTIME_qcom-capsule-firmware}"

QCOM_CAMXLIB_PACKAGE ?= "camxlib-lemans camxlib-nord camxlib-hamoa camxlib-shikra camxlib-talos"

# Device Trees specific to linux-qcom family of kernels
LINUX_QCOM_KERNEL_DEVICETREE ??= ""
KERNEL_DEVICETREE:append:pn-linux-qcom = " ${LINUX_QCOM_KERNEL_DEVICETREE}"
KERNEL_DEVICETREE:append:pn-linux-qcom-next = " ${LINUX_QCOM_KERNEL_DEVICETREE}"
KERNEL_DEVICETREE:append:pn-linux-qcom-rt = " ${LINUX_QCOM_KERNEL_DEVICETREE}"
KERNEL_DEVICETREE:append:pn-linux-qcom-next-rt = " ${LINUX_QCOM_KERNEL_DEVICETREE}"
KERNEL_DEVICETREE:append:pn-linux-yocto-fitimage = "${@' ' + (d.getVar('LINUX_QCOM_KERNEL_DEVICETREE') or '') if (d.getVar('PREFERRED_PROVIDER_virtual/kernel') or '').startswith('linux-qcom') else ''}"

# Fastboot expects an ext4 image, which needs to be 4096 aligned
IMAGE_FSTYPES ?= "ext4.gz"
IMAGE_ROOTFS_ALIGNMENT ?= "4096"

# XBL Config selection
QCOM_XBL_CONFIG ?= "${@bb.utils.contains("MACHINE_FEATURES", "kvm", "xbl_config_kvm.elf", "xbl_config.elf", d)}"

# UEFI DTB selection
QCOM_UEFI_DTB ?= "${@bb.utils.contains("MACHINE_FEATURES", "kvm", "uefi_dtbs_kvm.xz", "uefi_dtbs.xz", d)}"

# Android boot image settings
QCOM_BOOTIMG_KERNEL_BASE ?= "0x80000000"
QCOM_BOOTIMG_PAGE_SIZE ?= "4096"

# Default vfat sector size to 4096, compatible with UFS
QCOM_VFAT_SECTOR_SIZE ??= "4096"

# Default dtb image for the boot firmware (fit-based)
QCOM_DTB_DEFAULT ??= "multi-dtb"

# Devicetree embedded in the UKI; empty means dtb.bin supplies it instead.
# Boards override QCOM_UKI_DEVICETREE in their own machine configuration.
QCOM_UKI_DEVICETREE ??= ""

UKI_DEVICETREE ?= "${QCOM_UKI_DEVICETREE}"

# Default serial console for QCOM devices
SERIAL_CONSOLES ?= "115200;ttyMSM0"

# The Qualcomm hardware watchdogs accept at most 31-32 seconds, below the
# OE-Core default of 60 used for systemd RebootWatchdogSec.
WATCHDOG_TIMEOUT ?= "30"

# Increase INITRAMFS_MAXSIZE to 640 MiB to cover initramfs-kerneltest-full
# image.  All our boards (except db410c) have 2GiB and db410c has 1GiB of RAM,
# so this image would fit.
INITRAMFS_MAXSIZE = "655360"
# This initramfs is bigger than the others
INITRAMFS_MAXSIZE:pn-initramfs-test-full-image = "983040"
INITRAMFS_MAXSIZE:pn-initramfs-kerneltest-full-image = "983040"

# Use systemd-boot as the EFI bootloader
EFI_PROVIDER ?= "systemd-boot"

# Unified Kernel Image (UKI) name
EFI_LINUX_IMG ?= "linux-${MACHINE}.efi"

# Pass additional options to mkimage command
# The -E option enables external data in FIT images, which is essential for
# modular boot setups, secure boot workflows, and reducing image size.
# The -B 8 option enforces 8-byte alignment, as per QCOM UEFI requirements.
FIT_DTB_MKIMAGE_EXTRA_OPTS ?= "-E -B 8"

# Default values (machines override these)
QCOM_RT_CPU           ?= ""
QCOM_IRQAFF           ?= ""
QCOM_RCU_NOCBS        ?= ""
QCOM_RCU_EXPEDITED    ?= ""
QCOM_CPUIDLE_OFF      ?= ""

# Per-arg conditionals
RT_ARGS_ISOL  = "${@oe.utils.conditional('QCOM_RT_CPU',        '', '', \
                'isolcpus=${QCOM_RT_CPU}',              d)}"
RT_ARGS_IRQ   = "${@oe.utils.conditional('QCOM_IRQAFF',        '', '', \
                'irqaffinity=${QCOM_IRQAFF}',           d)}"
RT_ARGS_NOCBS = "${@oe.utils.conditional('QCOM_RCU_NOCBS',     '', '', \
                'rcu_nocbs=${QCOM_RCU_NOCBS}',          d)}"
RT_ARGS_EXP   = "${@oe.utils.conditional('QCOM_RCU_EXPEDITED', '', '', \
                'rcupdate.rcu_expedited=${QCOM_RCU_EXPEDITED}', d)}"
RT_ARGS_IDLE  = "${@oe.utils.conditional('QCOM_CPUIDLE_OFF',   '', '', \
                'cpuidle.off=${QCOM_CPUIDLE_OFF}',      d)}"

# Combine
RT_KERNEL_CMDLINE = "${RT_ARGS_ISOL} ${RT_ARGS_IRQ} ${RT_ARGS_NOCBS} \
                     ${RT_ARGS_EXP} ${RT_ARGS_IDLE} efi=runtime"

# Append only when RT kernel is selected
KERNEL_CMDLINE_EXTRA:append = "${@bb.utils.contains_any('PREFERRED_PROVIDER_virtual/kernel',\
                              'linux-qcom-rt linux-qcom-next-rt', \
                              ' ${RT_KERNEL_CMDLINE}', '', d)}"

# Disable the deep idle states of the RT CPU at boot; the other CPUs keep theirs
MACHINE_EXTRA_RRECOMMENDS:append = "${@bb.utils.contains_any('PREFERRED_PROVIDER_virtual/kernel', \
                                   'linux-qcom-rt linux-qcom-next-rt', \
                                   oe.utils.conditional('QCOM_RT_CPU', '', '', ' qcom-rt-cpuidle', d), '', d)}"
