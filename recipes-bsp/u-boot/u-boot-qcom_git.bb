require recipes-bsp/u-boot/u-boot-common.inc
require recipes-bsp/u-boot/u-boot.inc

inherit ${@'qcom-sign-common' if d.getVar('QCOM_UBOOT_SPL_FIT') == '1' else ''}

DEPENDS += "bc-native dtc-native gnutls-native python3-pyelftools-native qtestsign-native xxd-native"

QCOM_UBOOT_SPL_FIT ?= "0"
QCOM_UBOOT_SPL_FIT_ATF ?= ""
QCOM_UBOOT_SPL_FIT_TEE ?= ""
QCOM_UBOOT_SPL_FIT_FIRMWARE ?= ""
QCOM_UBOOT_SPL_FIT_XBL_SEC ?= ""
QCOM_SPL_FW_TYPE ?= "tz"
# "0" when the U-Boot config generates and signs spl/u-boot-spl.mbn itself.
QCOM_UBOOT_SPL_MBN_SIGN ?= "1"
# "qtestsign", or "sectools" to sign with the OEM keys if QCOM_FIRMWARE_SIGN_ENABLE is "1", else its test keys.
QCOM_UBOOT_SPL_SIGN ?= "${@'sectools' if d.getVar('QCOM_FIRMWARE_SIGN_ENABLE') == '1' else 'qtestsign'}"

# Boot firmware directory of ELFs split per PT_LOAD segment, with a
# manifest.json that fills in the UBOOT_FIT_LOADABLE_* varflags of each segment
# the machine hasn't set.
QCOM_UBOOT_SPL_FIT_SEGMENTS ?= ""

# "1" to load BL31 from bl31.elf split per PT_LOAD segment instead of bl31.bin.
QCOM_UBOOT_SPL_FIT_ATF_ELF ?= "0"

# The machines using the SPL FIT name the recipes providing the FIT images.
# The names stay empty for every other machine, so they add nothing there.
DEPENDS += "${QCOM_UBOOT_SPL_FIT_ATF} ${QCOM_UBOOT_SPL_FIT_TEE} ${QCOM_UBOOT_SPL_FIT_FIRMWARE}"
# Tools to annotate and sign the SPL, used as QCOM_FW_SWIV_PLATFORM and QCOM_UBOOT_SPL_SIGN select.
DEPENDS += "${@'sectools-native security-profiles-native swiv-build-utility-native' if d.getVar('QCOM_UBOOT_SPL_FIT') == '1' else ''}"

# The boot firmware recipe only deploys, so wait for its do_deploy. The FIT
# blobs staged from it are the files of the UBOOT_FIT_LOADABLES entries.
do_compile[depends] += "${@'%s:do_deploy' % d.getVar('QCOM_UBOOT_SPL_FIT_FIRMWARE') if d.getVar('QCOM_UBOOT_SPL_FIT_FIRMWARE') else ''}"
QCOM_UBOOT_SPL_FIT_FILES = "${@' '.join(filter(None, (d.getVarFlag('UBOOT_FIT_LOADABLE_FILENAME', image) for image in (d.getVar('UBOOT_FIT_LOADABLES') or '').split())))}"

COMPATIBLE_MACHINE:aarch64 = "(qcom)"

PV = "2026.10+2027.01-rc3+git"

SRC_TAG = "tag=qcom-next-v2027.01-rc3-20261211"
SRCREV_uboot = "6c048ebfa5ef2878820c92aa384229e9de14b0d8"

SRC_URI = "git://github.com/qualcomm-linux/u-boot.git;protocol=https;name=uboot;nobranch=1;${SRC_TAG}"
SRC_URI += " \
    file://0001-Add-support-for-OpenSSL-Provider-API.patch \
    file://disable-eficapsule-tool.cfg \
    file://efi-rt-volatile-store.cfg \
    ${@bb.utils.contains('MACHINE_FEATURES', 'optee', 'file://tfa-optee.cfg', '', d)} \
    ${@bb.utils.contains('MACHINE_FEATURES', 'kvm', 'file://gunyah-exit.cfg', 'file://no-gunyah-exit.cfg', d)} \
    ${@bb.utils.contains('SPL_SIGN_ENABLE', '1', 'file://spl-fit-signature.cfg', '', d)} \
"

python __anonymous() {
    ubootconfig = (d.getVar('UBOOT_CONFIG') or "").split()

    if len(ubootconfig) > 0:
        for config in ubootconfig:
            # Get the MBN header version for this specific config
            mbn_header = d.getVarFlag('BOARD_MBN_HEADER', config)

            if not mbn_header:
                mbn_header = ""

            d.appendVar('BOARD_MBN_HEADER', mbn_header + " ? ")
}

# The SPL links the XBL-sec ELF from the top of the source tree, so copy it
# there before the first build.
do_compile:prepend() {
    if [ -n "${QCOM_UBOOT_SPL_FIT_XBL_SEC}" ]; then
        install -m 0644 ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_UBOOT_SPL_FIT_XBL_SEC} ${S}/${QCOM_UBOOT_SPL_FIT_XBL_SEC}
    fi
}

uboot_compile_config:append() {
    if [ "${QCOM_UBOOT_SPL_FIT}" = "1" ]; then
        # Where uboot-sign's /incbin/ defaults expect them.
        if [ "${QCOM_UBOOT_SPL_FIT_ATF_ELF}" != "1" ]; then
            install -m 0644 ${RECIPE_SYSROOT}/firmware/${QCOM_UBOOT_SPL_FIT_ATF}/bl31.bin ${B}/${builddir}/bl31.bin
        fi
        install -m 0644 ${RECIPE_SYSROOT}${nonarch_base_libdir}/firmware/tee-raw.bin ${B}/${builddir}/tee-raw.bin
        if [ -n "${QCOM_UBOOT_SPL_FIT_FIRMWARE}" ]; then
            # From the boot firmware, or else built by TF-A
            for fit_file in ${QCOM_UBOOT_SPL_FIT_FILES}; do
                src=${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${fit_file}
                [ -f "$src" ] || src=${RECIPE_SYSROOT}/firmware/${QCOM_UBOOT_SPL_FIT_ATF}/${fit_file}
                [ -f "$src" ] || bbfatal "SPL FIT file ${fit_file} not found"
                install -D -m 0644 "$src" ${B}/${builddir}/${fit_file}
            done
        fi

        if [ -n "${QCOM_UBOOT_SPL_FIT_SEGMENTS}" ]; then
            rm -rf ${B}/${builddir}/${QCOM_UBOOT_SPL_FIT_SEGMENTS}
            cp -r ${DEPLOY_DIR_IMAGE}/${QCOM_BOOT_FILES_SUBDIR}/${QCOM_UBOOT_SPL_FIT_SEGMENTS} ${B}/${builddir}/${QCOM_UBOOT_SPL_FIT_SEGMENTS}
        fi
    fi
}

# The manifest is deployed by the boot firmware recipe, so read it at task time.
python qcom_spl_fit_segments() {
    import json

    segments = d.getVar('QCOM_UBOOT_SPL_FIT_SEGMENTS')
    if d.getVar('QCOM_UBOOT_SPL_FIT') != '1' or not segments:
        return

    manifest = os.path.join(d.getVar('DEPLOY_DIR_IMAGE'), d.getVar('QCOM_BOOT_FILES_SUBDIR'),
                            segments, 'manifest.json')
    try:
        with open(manifest) as f:
            data = json.load(f)
    except (OSError, ValueError) as e:
        bb.fatal('%s: %s' % (manifest, e))
    if data.get('version') != 1:
        bb.fatal('%s: unsupported manifest version %s' % (manifest, data.get('version')))

    def set_flag(var, name, value):
        if value is not None and not d.getVarFlag(var, name):
            d.setVarFlag(var, name, value)

    for image in data['images']:
        for segment in image['segments']:
            name = segment['name']
            set_flag('UBOOT_FIT_LOADABLE_FILENAME', name, os.path.join(segments, segment['file']))
            set_flag('UBOOT_FIT_LOADABLE_LOADADDRESS', name, segment['load'])
            set_flag('UBOOT_FIT_LOADABLE_ENTRYPOINT', name, segment['entry'])
            set_flag('UBOOT_FIT_LOADABLE_ARCH', name, image['arch'])
            # Only the segments the SPL jumps to carry an os.
            if segment['entry'] is not None:
                set_flag('UBOOT_FIT_LOADABLE_OS', name, image['os'])
}
do_uboot_assemble_fitimage[prefuncs] += "qcom_spl_fit_segments"
QCOM_FIRMWARE_SIGN_SECPROFILE[vardepvalue] = "${@d.getVar('QCOM_FIRMWARE_SIGN_SECPROFILE') if d.getVar('QCOM_UBOOT_SPL_SIGN') == 'sectools' else ''}"
do_uboot_assemble_fitimage[file-checksums] += "${@qcom_firmware_sign_key_checksums(d) if d.getVar('QCOM_UBOOT_SPL_FIT') == '1' and d.getVar('QCOM_FIRMWARE_SIGN_ENABLE') == '1' else ''}"

# The segment holding the entry point becomes atf, the others post-ddr loadables.
python qcom_spl_fit_atf_elf() {
    import struct

    if d.getVar('QCOM_UBOOT_SPL_FIT') != '1' or d.getVar('QCOM_UBOOT_SPL_FIT_ATF_ELF') != '1':
        return

    elf = os.path.join(d.getVar('RECIPE_SYSROOT'), 'firmware', d.getVar('QCOM_UBOOT_SPL_FIT_ATF'), 'bl31.elf')
    with open(elf, 'rb') as f:
        data = f.read()
    if data[:6] != b'\x7fELF\x02\x01':
        bb.fatal('%s: not a little-endian ELF64' % elf)
    entry, phoff = struct.unpack_from('<QQ', data, 0x18)
    phentsize, phnum = struct.unpack_from('<HH', data, 0x36)

    outdir = os.path.join(d.getVar('B'), 'bl31-elf')
    bb.utils.remove(outdir, recurse=True)
    bb.utils.mkdirhier(outdir)

    found = False
    loadables = []
    for i in range(phnum):
        p_type, _, offset, _, paddr, filesz = struct.unpack_from('<IIQQQQ', data, phoff + i * phentsize)
        if p_type != 1 or not filesz:
            continue
        name = 'bl31_%d' % (len(loadables) + found + 1)
        path = os.path.join(outdir, name + '.bin')
        with open(path, 'wb') as f:
            f.write(data[offset:offset + filesz])
        if paddr <= entry < paddr + filesz:
            found = True
            d.setVar('UBOOT_FIT_ARM_TRUSTED_FIRMWARE_IMAGE', path)
            d.setVar('UBOOT_FIT_ARM_TRUSTED_FIRMWARE_LOADADDRESS', hex(paddr))
            d.setVar('UBOOT_FIT_ARM_TRUSTED_FIRMWARE_ENTRYPOINT', hex(entry))
        else:
            loadables.append(name)
            d.setVarFlag('UBOOT_FIT_LOADABLE_FILENAME', name, path)
            d.setVarFlag('UBOOT_FIT_LOADABLE_LOADADDRESS', name, hex(paddr))
            d.setVarFlag('UBOOT_FIT_LOADABLE_DESCRIPTION', name, 'BL31 segment at %s' % hex(paddr))
    if not found:
        bb.fatal('%s: no PT_LOAD segment holds the entry point %s' % (elf, hex(entry)))

    d.appendVar('UBOOT_FIT_LOADABLES', ' ' + ' '.join(loadables))
    d.appendVar('UBOOT_FIT_CONF_LOADABLES', ' ' + ' '.join(loadables))
}
do_uboot_assemble_fitimage[prefuncs] += "qcom_spl_fit_atf_elf"

# Rebuild the SPL after uboot-sign and sign it with QCOM_UBOOT_SPL_SIGN.
uboot_assemble_fitimage_helper:append() {
    if [ "${QCOM_UBOOT_SPL_FIT}" = "1" ]; then
        mbn_header=$(uboot_config_get_indexed_value "${BOARD_MBN_HEADER}" $i)
        [ -n "${mbn_header}" ] || mbn_header="v6"

        case "${QCOM_UBOOT_SPL_SIGN}" in
        sectools)
            ;;
        qtestsign)
            [ "${QCOM_FIRMWARE_SIGN_ENABLE}" != "1" ] || bbfatal "QCOM_FIRMWARE_SIGN_ENABLE = \"1\" needs QCOM_UBOOT_SPL_SIGN = \"sectools\""
            ;;
        *)
            bbfatal "QCOM_UBOOT_SPL_SIGN must be \"qtestsign\" or \"sectools\", not \"${QCOM_UBOOT_SPL_SIGN}\""
            ;;
        esac

        if [ "${QCOM_UBOOT_SPL_MBN_SIGN}" = "1" ] || [ "${QCOM_UBOOT_SPL_SIGN}" = "sectools" ]; then
            spl_target=spl/u-boot-spl.elf
        else
            spl_target=spl/u-boot-spl.mbn
        fi

        rm -f ${spl_target} u-boot-spl.mbn
        (unset LDFLAGS CFLAGS; oe_runmake -C ${S} O=${B}/${builddir} ${UBOOT_MAKE_OPTS} ${spl_target})

        if [ "${QCOM_UBOOT_SPL_SIGN}" = "sectools" ]; then
            rm -rf spl-sign
            mkdir spl-sign
            if [ -n "${QCOM_FW_SWIV_PLATFORM}" ]; then
                swiv_build_utility spl-sign/u-boot-spl-unsigned.elf spl/u-boot-spl.elf ${QCOM_FW_SWIV_PLATFORM}
            else
                install -m 0644 spl/u-boot-spl.elf spl-sign/u-boot-spl-unsigned.elf
            fi
            install -m 0644 spl-sign/u-boot-spl-unsigned.elf spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE}
            if [ "${QCOM_FIRMWARE_SIGN_ENABLE}" = "1" ]; then
                qcom_firmware_sign_check_prereqs
                qcom_sign_verify_file ${B}/${builddir}/spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE}
            else
                [ -f "${QCOM_FIRMWARE_SIGN_SECPROFILE_PATH}" ] || bbfatal "Security profile not found: '${QCOM_FIRMWARE_SIGN_SECPROFILE_PATH}'"
                image_id=$(qcom_sign_lookup_image_id ${QCOM_UBOOT_SPL_FLASH_IMAGE})
                [ -n "${image_id}" ] || bbfatal "${QCOM_UBOOT_SPL_FLASH_IMAGE}: not in QCOM_FIRMWARE_SIGN_IMAGE_ID_MAP"
                bbnote "sectools test-sign ${QCOM_UBOOT_SPL_FLASH_IMAGE} as ${image_id}"
                ${QCOM_FIRMWARE_SIGN_SECTOOLS} secure-image --sign spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE} \
                    --image-id=${image_id} --security-profile ${QCOM_FIRMWARE_SIGN_SECPROFILE_PATH} \
                    --signing-mode TEST --outfile spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE} \
                    || bbfatal "Signing ${QCOM_UBOOT_SPL_FLASH_IMAGE} failed"
            fi
            if cmp -s spl-sign/u-boot-spl-unsigned.elf spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE}; then
                bbfatal "${QCOM_UBOOT_SPL_FLASH_IMAGE}: the SPL was not signed, see the warnings above"
            fi
            mv spl-sign/${QCOM_UBOOT_SPL_FLASH_IMAGE} u-boot-spl.mbn
            rm -rf spl-sign
        elif [ "${QCOM_UBOOT_SPL_MBN_SIGN}" = "1" ]; then
            export CRYPTOGRAPHY_OPENSSL_NO_LEGACY=1
            spl_elf=spl/u-boot-spl.elf
            if [ -n "${QCOM_FW_SWIV_PLATFORM}" ]; then
                swiv_build_utility u-boot-spl-swiv.elf spl/u-boot-spl.elf ${QCOM_FW_SWIV_PLATFORM}
                spl_elf=u-boot-spl-swiv.elf
            fi
            qtestsign -${mbn_header} ${QCOM_SPL_FW_TYPE} -o u-boot-spl.mbn ${spl_elf}
            rm -f u-boot-spl-swiv.elf
        else
            install -m 0644 spl/u-boot-spl.mbn u-boot-spl.mbn
        fi
    fi
}

uboot_deploy_config:append() {
    if [ "${QCOM_UBOOT_SPL_FIT}" = "1" ]; then
        if [ -f ${B}/${builddir}/u-boot-spl.mbn ]; then
            install -m 0644 ${B}/${builddir}/u-boot-spl.mbn ${DEPLOYDIR}/u-boot-spl-${type}.mbn
        fi
    elif [ -f ${B}/${builddir}/u-boot.mbn ]; then
        install -m 0644 ${B}/${builddir}/u-boot.mbn ${DEPLOYDIR}/u-boot-${type}.mbn
    fi
}
