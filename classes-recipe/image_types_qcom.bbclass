# Copyright (c) 2023-2024 Qualcomm Innovation Center, Inc. All rights reserved.
# SPDX-License-Identifier: BSD-3-Clause-Clear

inherit image_types

IMAGE_TYPES += "qcomflash"

QCOM_BOOT_FIRMWARE ?= ""
QCOM_CDT_FIRMWARE ?= ""
PREFERRED_PROVIDER_virtual/qcom-capsule-firmware ?= ""
QCOM_CAPSULE_FIRMWARE ?= "${PREFERRED_PROVIDER_virtual/qcom-capsule-firmware}"

QCOM_UBOOT_SPL_FIT ?= "0"
QCOM_UBOOT_SPL_IMAGE ?= "u-boot-spl-${UBOOT_CONFIG_DEFAULT}.mbn"
QCOM_UBOOT_SPL_FLASH_IMAGE ?= "tz.mbn"
QCOM_UBOOT_FIT_IMAGE ?= "u-boot-fitImage"

QCOM_TFA_FIP_FLASH ?= "0"
QCOM_TFA_RECIPE ?= ""
QCOM_TFA_FIP_IMAGE ?= "fip.elf"
QCOM_TFA_TZ_IMAGE ?= "bl2.mbn"

QCOM_OPTEE_RECIPE ?= ""

QCOM_ESP_IMAGE ?= "${@bb.utils.contains("MACHINE_FEATURES", "efi", "esp-qcom-image", "", d)}"
QCOM_ESP_FILE ?= "${@'${DEPLOY_DIR_IMAGE}/${QCOM_ESP_IMAGE}-${MACHINE}${IMAGE_NAME_SUFFIX}.vfat' if d.getVar('QCOM_ESP_IMAGE') else ''}"

QCOM_DTB_FILE ?= "dtb.bin"

QCOM_BOOT_FILES_SUBDIR ?= ""
QCOM_PARTITION_FILES_SUBDIR ??= "${QCOM_BOOT_FILES_SUBDIR}"
QCOM_PARTITION_FILES_SUBDIR_SPINOR ??= ""

QCOM_PARTITION_CONF ?= "qcom-partition-conf"

# Programmer the bundle is flashed with.
QCOM_FLASH_PROGRAMMER ?= "prog_firehose_ddr.elf"

# Boards that run this image, each flashed from variants/<name>, with these
# options as varflags named after the board:
#   QCOM_FLASH_VARIANT_CDT[<name>]         CDT, named like QCOM_CDT_FILE
#   QCOM_FLASH_VARIANT_PROGRAMMER[<name>]  defaults to QCOM_FLASH_PROGRAMMER
# The bundle root flashes QCOM_FLASH_VARIANT_DEFAULT, the first board unless
# set, and takes QCOM_CDT_FILE and its programmer from it.
QCOM_FLASH_VARIANTS ??= ""
QCOM_FLASH_VARIANT_DEFAULT ??= ""

IMAGE_QCOMFLASH_FS_TYPE ??= "ext4"

QCOMFLASH_DIR = "${IMGDEPLOYDIR}/${IMAGE_NAME}.qcomflash"
IMAGE_CMD:qcomflash = "create_qcomflash_pkg"
do_image_qcomflash[dirs] = "${QCOMFLASH_DIR}"
do_image_qcomflash[cleandirs] = "${QCOMFLASH_DIR}"
do_image_qcomflash[depends] += "${@ ['', '${QCOM_PARTITION_CONF}:do_deploy'][d.getVar('QCOM_PARTITION_CONF') != '']} \
                                ${@ ['', '${QCOM_BOOT_FIRMWARE}:do_deploy'][d.getVar('QCOM_BOOT_FIRMWARE') != '']} \
                                ${@ ['', '${QCOM_CDT_FIRMWARE}:do_deploy'][d.getVar('QCOM_CDT_FIRMWARE') != '']} \
                                ${@ ['', '${QCOM_CAPSULE_FIRMWARE}:do_deploy'][d.getVar('QCOM_CAPSULE_FIRMWARE') != '']} \
                                pigz-native:do_populate_sysroot virtual/kernel:do_deploy \
				${@'virtual/kernel:do_qcom_dtbbin_deploy' if 'linux-qcom-dtbbin' in (d.getVar('KERNEL_CLASSES') or '').split() else ''} \
				${@'virtual/kernel:do_qcom_img_deploy' if 'linux-qcom-bootimg' in (d.getVar('KERNEL_CLASSES') or '').split() else ''} \
				${@'virtual/bootloader:do_deploy' if d.getVar('PREFERRED_PROVIDER_virtual/bootloader') else  ''} \
				${@'${QCOM_ESP_IMAGE}:do_image_complete' if d.getVar('QCOM_ESP_IMAGE') != '' else  ''} \
				${@'${QCOM_TFA_RECIPE}:do_deploy' if d.getVar('QCOM_TFA_RECIPE') else  ''} \
				${@'${QCOM_OPTEE_RECIPE}:do_deploy' if d.getVar('QCOM_OPTEE_RECIPE') else  ''} \
				${@'abl2esp:do_deploy' if d.getVar('ABL_SIGNATURE_VERSION') else  ''}"
IMAGE_TYPEDEP:qcomflash += "${IMAGE_QCOMFLASH_FS_TYPE}"

# The tarball is created by a postfunc, so a class that adds files to the
# bundle can prepend its own postfunc and run after every artefact is in
# place (see qcomflash-vip.bbclass).
do_image_qcomflash[postfuncs] += "create_qcomflash_tarball"

# Add the signed VIP digest table (qcomflash-vip.bbclass); defaults to on
# whenever firmware signing is on.
QCOMFLASH_VIP ??= "${QCOM_FIRMWARE_SIGN_ENABLE}"
inherit_defer ${@'qcomflash-vip' if d.getVar('QCOMFLASH_VIP') == '1' else ''}

deploy_partition_files() {
    for pbin in $1/gpt_main*.bin $1/gpt_backup*.bin \
                $1/gpt_both*.bin $1/zeros_*.bin \
                $1/rawprogram[0-9].xml $1/patch*.xml ; do
        install -m 0644 ${pbin} $2
    done

    if [ -e "$1/contents.xml" ]; then
        install -m 0644 "$1/contents.xml" $2/contents.xml
    fi
}

install_debug_elf() {
    if [ -f "$1" ] && [ ! -e "$2" ]; then
        install -m 0644 "$1" "$2"
    fi
}

create_qcomflash_pkg() {
    # esp image
    [ -n "${QCOM_ESP_FILE}" ] && cp -l -L ${QCOM_ESP_FILE} efi.bin

    # dtb image
    if [ -n "${QCOM_DTB_DEFAULT}" ] && \
                [ -f "${DEPLOY_DIR_IMAGE}/dtb-${QCOM_DTB_DEFAULT}-image.vfat" ]; then
        # default image
        install -m 0644 ${DEPLOY_DIR_IMAGE}/dtb-${QCOM_DTB_DEFAULT}-image.vfat ${QCOM_DTB_FILE}
        # copy all images so they can be made available via the same tarball
        for dtbimg in ${DEPLOY_DIR_IMAGE}/dtb-*-image.vfat; do
            install -m 0644 ${dtbimg} .
        done
    fi

    # vmlinux
    [ -e "${DEPLOY_DIR_IMAGE}/vmlinux" -a \
        ! -e "vmlinux" ] && \
        install -m 0644 "${DEPLOY_DIR_IMAGE}/vmlinux" vmlinux

    # Unstripped U-Boot, TF-A and OP-TEE ELFs, for debugging
    if [ -n "${UBOOT_CONFIG_DEFAULT}" ]; then
        install_debug_elf "${DEPLOY_DIR_IMAGE}/u-boot-${UBOOT_CONFIG_DEFAULT}.elf" u-boot.elf
        install_debug_elf "${DEPLOY_DIR_IMAGE}/u-boot-spl-${UBOOT_CONFIG_DEFAULT}.elf" u-boot-spl.elf
    fi
    if [ -n "${QCOM_TFA_RECIPE}" ]; then
        install_debug_elf "${DEPLOY_DIR_IMAGE}/${QCOM_TFA_RECIPE}/bl2.elf" bl2.elf
        install_debug_elf "${DEPLOY_DIR_IMAGE}/${QCOM_TFA_RECIPE}/bl31.elf" bl31.elf
    fi
    if [ -n "${QCOM_OPTEE_RECIPE}" ]; then
        install_debug_elf "${DEPLOY_DIR_IMAGE}/${QCOM_OPTEE_RECIPE}/tee.elf" tee.elf
    fi

    # Legacy boot images
    if [ -n "${QCOM_DTB_DEFAULT}" ]; then
        [ -e "${DEPLOY_DIR_IMAGE}/boot-initramfs-${QCOM_DTB_DEFAULT}-${MACHINE}.img" -a \
            ! -e "boot.img" ] && \
            install -m 0644 "${DEPLOY_DIR_IMAGE}/boot-initramfs-${QCOM_DTB_DEFAULT}-${MACHINE}.img" boot.img
        [ -e "${DEPLOY_DIR_IMAGE}/boot-${QCOM_DTB_DEFAULT}-${MACHINE}.img" -a \
            ! -e "boot.img" ] && \
            install -m 0644 "${DEPLOY_DIR_IMAGE}/boot-${QCOM_DTB_DEFAULT}-${MACHINE}.img" boot.img
    fi
    [ -e "${DEPLOY_DIR_IMAGE}/boot-${MACHINE}.img" -a \
        ! -e "boot.img" ] && \
        install -m 0644 "${DEPLOY_DIR_IMAGE}/boot-${MACHINE}.img" boot.img

    # rootfs image
    cp -l -L ${IMGDEPLOYDIR}/${IMAGE_LINK_NAME}.${IMAGE_QCOMFLASH_FS_TYPE} rootfs.img

    # partition bins/xml files
    if [ -n "${QCOM_PARTITION_FILES_SUBDIR}" ]; then
        deploy_partition_files ${DEPLOY_DIR_IMAGE}/${QCOM_PARTITION_FILES_SUBDIR} .
    fi

    if [ -n "${QCOM_BOOT_FILES_SUBDIR}" ]; then
        # install CDT file if present,for targets with spinor, CDT file
        # will be in spinor subfolder instead of root folder
        if [ -n "${QCOM_CDT_FILE}" ] && [ -e "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_CDT_FILE}.bin" ]; then
            install -m 0644 ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_CDT_FILE}.bin cdt.bin
        fi

        # boot firmware
        for bfw in `find ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR} -maxdepth 1 -type f \
                \( -name '*.elf' ! -name 'abl2esp*.elf' ! -name 'xbl_config*.elf' ! -name 'uefi_dtbs_*.elf' ! -name 'uefi.elf' \) -o \
                -name '*.mbn*' -o \
                -name '*.melf*' -o \
                -name '*.fv' -o \
                -name '*.img' -o \
                -name 'cdt_*.bin' -o \
                -name 'dcb.bin' -o \
                -name 'dcp.bin' -o \
                -name 'logfs_*.bin' -o \
                -name 'psi.bin' -o \
                -name 'qsahara_*.xml' -o \
                -name 'sec.dat' -o \
                -name 'soccp*.bin' -o \
                -name 'xbl_config_devprg.elf'` ; do
            install -m 0644 ${bfw} .
        done

        # xbl_config
        # Prefer the OEM-cert-injected xbl_config deployed by the capsule recipe
        # when available.
        if [ -n "${QCOM_CAPSULE_FIRMWARE}" ] && \
                [ -f "${DEPLOY_DIR_IMAGE}/xbl_config-with-oem-cert.elf" ]; then
            install -m 0644 "${DEPLOY_DIR_IMAGE}/xbl_config-with-oem-cert.elf" xbl_config.elf
        elif [ -f "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_XBL_CONFIG}" ]; then
            install -m 0644 "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_XBL_CONFIG}" xbl_config.elf
        fi

        # uefi_dtbs
        case "${QCOM_UEFI_DTB}" in
        *.elf)
            if [ -f "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_UEFI_DTB}" ]; then
                install -m 0644 "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_UEFI_DTB}" uefi_dtbs.elf
            fi
            ;;
        esac

        # bootloader selection
        bootloader_bin="${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/uefi.elf"
        bootloader_provider='${PREFERRED_PROVIDER_virtual/bootloader}'
        if [ "${QCOM_TFA_FIP_FLASH}" = "1" ]; then
            bootloader_bin="${DEPLOY_DIR_IMAGE}/${QCOM_TFA_RECIPE}/${QCOM_TFA_FIP_IMAGE}"
            tz_image="${DEPLOY_DIR_IMAGE}/${QCOM_TFA_RECIPE}/${QCOM_TFA_TZ_IMAGE}"
            if [ ! -f "$tz_image" ]; then
                bbfatal "TF-A trust-zone image '$tz_image' not found; cannot flash FIP boot"
            fi
            install -m 0644 "$tz_image" tz.mbn
        else
            case "$bootloader_provider" in
                u-boot*)
                    if [ "${QCOM_UBOOT_SPL_FIT}" = "1" ]; then
                        bootloader_bin="${DEPLOY_DIR_IMAGE}/${QCOM_UBOOT_FIT_IMAGE}"
                        if [ -f "${DEPLOY_DIR_IMAGE}/${QCOM_UBOOT_SPL_IMAGE}" ]; then
                            install -m 0644 "${DEPLOY_DIR_IMAGE}/${QCOM_UBOOT_SPL_IMAGE}" ${QCOM_UBOOT_SPL_FLASH_IMAGE}
                        fi
                    else
                        bootloader_bin="${DEPLOY_DIR_IMAGE}/u-boot-${UBOOT_CONFIG_DEFAULT}.mbn"
                    fi
                    ;;
            esac
        fi
        if [ -f "${bootloader_bin}" ]; then
            install -m 0644 "${bootloader_bin}" uefi.elf
        fi

        # sail nor firmware
        if [ -d "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/sail_nor" ]; then
            install -d sail_nor
            find "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/sail_nor" -maxdepth 1 -type f -exec install -m 0644 {} sail_nor \;
        fi

        # SPI-NOR firmware, partition bins, CDT etc.
        if [ -d "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor" ]; then
            install -d spinor
            # spinor boot firmware
            for bfw in `find ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor -maxdepth 1 -type f \
                    \( -name '*.bin' -o \
                       -name '*.elf' -o \
                       -name '*.fv'  -o \
                       -name '*.lzma' -o \
                       -name '*.mbn' -o \
                       -name '*.melf' -o \
                       -name '*.xz' -o \
                       -name 'qsahara_*.xml' \) \
                    ! -name 'uefi_dtbs*.xz'` ; do
                install -m 0644 ${bfw} spinor
            done

            # partition bins/xml files
            if [ -n "${QCOM_PARTITION_FILES_SUBDIR_SPINOR}" ]; then
                deploy_partition_files ${DEPLOY_DIR_IMAGE}/${QCOM_PARTITION_FILES_SUBDIR_SPINOR} spinor
            fi

            # cdt file
            if [ -n "${QCOM_CDT_FILE}" ] && \
                    [ -e "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor/${QCOM_CDT_FILE}.bin" ]; then
                install -m 0644 ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor/${QCOM_CDT_FILE}.bin spinor/cdt.bin
            fi

            # uefi dtb
            # Prefer the OEM-cert-injected uefi_dtbs deployed by
            # firmware-qcom-oem-cert when available.  Mirrors the xbl_config
            # substitution above, for SPI-NOR-boot targets (e.g. hamoa) that
            # carry QcCapsuleRootCert in uefi_dtbs.elf rather than
            # xbl_config.elf.
            if [ -n "${QCOM_CAPSULE_FIRMWARE}" ] && \
                    [ -f "${DEPLOY_DIR_IMAGE}/uefi_dtbs-with-oem-cert.xz" ]; then
                install -m 0644 "${DEPLOY_DIR_IMAGE}/uefi_dtbs-with-oem-cert.xz" spinor/uefi_dtbs.xz
            elif [ -n "${QCOM_UEFI_DTB}" ] && \
                    [ -f "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor/${QCOM_UEFI_DTB}" ]; then
                install -m 0644 "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor/${QCOM_UEFI_DTB}" spinor/uefi_dtbs.xz
            fi

            # dtb image
            if [ -n "${QCOM_DTB_FILE}" ]; then
                install -m 0644 ${DEPLOY_DIR_IMAGE}/dtb-${QCOM_DTB_DEFAULT}-image.vfat spinor/${QCOM_DTB_FILE}
            fi

            # copy programer to support flash of HLOS images
            find "${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/spinor" -maxdepth 1 -type f -name 'xbl_s_devprg_ns.melf' -exec install -m 0644 {} . \;
        fi
    fi

    # abl2esp
    if [ -e "${DEPLOY_DIR_IMAGE}/abl2esp-${ABL_SIGNATURE_VERSION}.elf" ]; then
        install -m 0644 "${DEPLOY_DIR_IMAGE}/abl2esp-${ABL_SIGNATURE_VERSION}.elf" .
    fi

    # capsule image
    if [ -n "${QCOM_CAPSULE_FIRMWARE}" ] && \
            [ -f "${DEPLOY_DIR_IMAGE}/${QCOM_CAPSULE_FIRMWARE}.cap" ]; then
        install -m 0644 "${DEPLOY_DIR_IMAGE}/${QCOM_CAPSULE_FIRMWARE}.cap" .
    fi

    create_qcomflash_variants
}

# Check QCOM_FLASH_VARIANTS and resolve it into QCOM_FLASH_VARIANT_LIST, a
# "<name>:<cdt>:<programmer>" entry per variant, so that the varflags are
# part of the task signature. QCOM_FLASH_ROOT_PROGRAMMER is the programmer
# of the bundle root.
python () {
    import re

    d.setVar('QCOM_FLASH_VARIANT_LIST', '')
    d.setVar('QCOM_FLASH_ROOT_PROGRAMMER', d.getVar('QCOM_FLASH_PROGRAMMER'))
    variants = (d.getVar('QCOM_FLASH_VARIANTS') or '').split()
    if not variants:
        return

    def check_name(value, what):
        if value in ('.', '..') or not re.fullmatch(r'[A-Za-z0-9._-]+', value):
            bb.fatal("qcomflash: %s '%s' must be a file name of [A-Za-z0-9._-]" % (what, value))

    cdts = {}
    programmers = {}
    entries = []
    for name in variants:
        check_name(name, 'variant name')
        if name in cdts:
            bb.fatal("qcomflash: variant %s is listed more than once in QCOM_FLASH_VARIANTS" % name)
        cdt = d.getVarFlag('QCOM_FLASH_VARIANT_CDT', name)
        if not cdt:
            bb.fatal("qcomflash: variant %s has no QCOM_FLASH_VARIANT_CDT[%s]" % (name, name))
        check_name(cdt, 'CDT of variant %s' % name)
        programmer = d.getVarFlag('QCOM_FLASH_VARIANT_PROGRAMMER', name) or \
            d.getVar('QCOM_FLASH_PROGRAMMER')
        check_name(programmer, 'programmer of variant %s' % name)
        cdts[name] = cdt
        programmers[name] = programmer
        entries.append('%s:%s:%s' % (name, cdt, programmer))
    d.setVar('QCOM_FLASH_VARIANT_LIST', ' '.join(entries))

    default = d.getVar('QCOM_FLASH_VARIANT_DEFAULT') or variants[0]
    if default not in cdts:
        bb.fatal("qcomflash: QCOM_FLASH_VARIANT_DEFAULT %s is not in QCOM_FLASH_VARIANTS" % default)
    d.setVar('QCOM_FLASH_ROOT_PROGRAMMER', programmers[default])
    cdt_file = d.getVar('QCOM_CDT_FILE')
    if not cdt_file:
        d.setVar('QCOM_CDT_FILE', cdts[default])
    elif cdt_file != cdts[default]:
        bb.fatal("qcomflash: QCOM_CDT_FILE %s is not the CDT of the default variant %s; "
                 "set QCOM_FLASH_VARIANT_DEFAULT, add the board to QCOM_FLASH_VARIANTS "
                 "or clear QCOM_FLASH_VARIANTS" % (cdt_file, default))
}

# Write variants/<name> for each variant: a copy of its programmer, its
# Sahara configs and XMLs with ../../ paths (links break on Windows) and the
# variant's CDT, and its own contents.xml. A Sahara config as the programmer
# loads the programmer ELF from the root, so the ELF is not copied. contents.xml
# can list more than one device_programmer (e.g. a lite firehose variant, or the
# Sahara-loaded images on top of the Sahara config itself), so only the entry
# naming the variant's own $programmer is left pointing at the bundle, not
# every entry tagged device_programmer.
create_qcomflash_variants() {
    for variant in ${QCOM_FLASH_VARIANT_LIST}; do
        name="${variant%%:*}"
        programmer="${variant##*:}"
        cdt="${variant#*:}"
        cdt="${cdt%:*}"
        if [ ! -f "$cdt.bin" ]; then
            bbfatal "qcomflash: CDT $cdt.bin for variant $name not found in the bundle"
        fi
        if [ ! -f "$programmer" ]; then
            bbfatal "qcomflash: programmer $programmer for variant $name not found in the bundle"
        fi

        vdir="variants/$name"
        install -d "$vdir"
        case "$programmer" in
        qsahara_*.xml) ;;  # written with the Sahara configs below
        *) install -m 0644 "$programmer" "$vdir" ;;
        esac
        for xml in rawprogram[0-9].xml patch*.xml; do
            [ -f "$xml" ] || continue
            sed -e 's|filename="\([^"][^"]*\)"|filename="../../\1"|g' \
                -e 's|filename="\.\./\.\./DISK"|filename="DISK"|g' \
                -e "s|filename=\"\.\./\.\./cdt\.bin\"|filename=\"../../$cdt.bin\"|g" \
                "$xml" > "$vdir/$xml"
        done
        if ! grep -qF "filename=\"../../$cdt.bin\"" "$vdir"/rawprogram[0-9].xml 2>/dev/null; then
            bbfatal "qcomflash: no rawprogram XML programs cdt.bin, cannot create variant $name"
        fi
        # Sahara configs load the programmer and its images from the root
        for sahara in qsahara_*.xml; do
            [ -f "$sahara" ] || continue
            sed -e 's|image_path="\([^"][^"]*\)"|image_path="../../\1"|g' \
                "$sahara" > "$vdir/$sahara"
        done

        # contents.xml: every file it references lives at the bundle root,
        # except the rawprogram/patch XMLs (already distinguished by their
        # flavor="default" file_path, so untouched here) and $programmer
        # itself, just written above into $vdir under its own name. Point
        # everything else at ../.. , and point the cdt entry at this
        # variant's own CDT instead of the default one.
        if [ -f contents.xml ]; then
            sed -e "/<file_name>/{N;s|<file_name>cdt\.bin</file_name>|<file_name>$cdt.bin</file_name>|;/<file_name>$programmer<\/file_name>/!s|<file_path>\.</file_path>|<file_path>../..</file_path>|}" \
                contents.xml > "$vdir/contents.xml"
        fi
    done
}

create_qcomflash_tarball() {
    # Create qcomflash tarball
    ${IMAGE_CMD_TAR} --numeric-owner --transform="s,^\./,${IMAGE_BASENAME}-${MACHINE}/," -cf- . | pigz -p ${BB_NUMBER_THREADS} -6 -n --rsyncable > ${IMGDEPLOYDIR}/${IMAGE_NAME}.qcomflash.tar.gz
    ln -sf ${IMAGE_NAME}.qcomflash.tar.gz ${IMGDEPLOYDIR}/${IMAGE_LINK_NAME}.qcomflash.tar.gz
}
create_qcomflash_tarball[dirs] = "${QCOMFLASH_DIR}"
create_qcomflash_tarball[vardepsexclude] += "BB_NUMBER_THREADS DATETIME"

create_qcomflash_pkg[vardepsexclude] += "BB_NUMBER_THREADS DATETIME"
