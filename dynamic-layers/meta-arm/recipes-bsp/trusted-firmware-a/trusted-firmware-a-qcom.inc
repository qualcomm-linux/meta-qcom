require recipes-bsp/trusted-firmware-a/trusted-firmware-a.inc

DEPENDS += "qtestsign-native"

# u-boot-qcom is only needed to pull u-boot.bin into the FIP. The SPL FIT flow
# builds no FIP, and u-boot-qcom depends on this recipe for BL31, so keeping
# the dependency both ways would make bitbake reject the task graph.
DEPENDS += "${@bb.utils.contains('QCOM_UBOOT_SPL_FIT', '1', '', 'u-boot-qcom', d)}"

DEPENDS += "${@'swiv-build-utility-native' if d.getVar('QCOM_FW_SWIV_PLATFORM') else ''}"

PV = "2.15.0-qcom-g5620e8fb-20261214+git"

SRC_TAG = "tag=qcom-next-2.15+g5620e8fb-20261214"
SRC_URI = "git://github.com/qualcomm-linux/trusted-firmware-a.git;protocol=https;name=tfa;nobranch=1;${SRC_TAG}"
SRCREV_tfa = "3bc9f1baa96dd61ff031ce216066e83d5d03bc9b"

LIC_FILES_CHKSUM += "file://docs/license.rst;md5=6ed7bace7b0bc63021c6eba7b524039e"

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(qcom)"

python () {
    if not d.getVar('FIP_ELF_ADDR'):
        bb.fatal('FIP_ELF_ADDR must be set by the device recipe')
}

TFA_BUILD_TARGET = "${@bb.utils.contains('QCOM_UBOOT_SPL_FIT', '1', 'bl31', 'bl2 bl31 fip', d)}"
TFA_SPD = "opteed"

EXTRA_OEMAKE:append = " \
    BL32=${RECIPE_SYSROOT}/${nonarch_base_libdir}/firmware/tee-raw.bin \
    BL33=${DEPLOY_DIR_IMAGE}/u-boot.bin \
   "

do_compile[depends] += "${@bb.utils.contains('QCOM_UBOOT_SPL_FIT', '1', '', 'u-boot-qcom:do_deploy', d)}"

do_install:append() {
    # Nothing to wrap and sign without a FIP.
    if [ "${QCOM_UBOOT_SPL_FIT}" != "1" ]; then
        export CRYPTOGRAPHY_OPENSSL_NO_LEGACY=1

        ${OBJCOPY} -I binary -B aarch64 -O elf64-littleaarch64 ${D}${FIRMWARE_DIR}/fip.bin ${D}${FIRMWARE_DIR}/fip.o
        ${LD} ${D}${FIRMWARE_DIR}/fip.o -o ${D}${FIRMWARE_DIR}/fip_unsigned.elf -EL -T ${S}/tools/qti/fip-elf.lds --defsym=ELFENTRY=${FIP_ELF_ADDR} -Ttext=${FIP_ELF_ADDR}
        rm -f ${D}${FIRMWARE_DIR}/fip.o

        qtestsign -v6 aboot -o ${D}${FIRMWARE_DIR}/fip.elf ${D}${FIRMWARE_DIR}/fip_unsigned.elf
        rm -f ${D}${FIRMWARE_DIR}/fip_unsigned.elf

        bl2_elf=${D}${FIRMWARE_DIR}/bl2.elf
        if [ -n "${QCOM_FW_SWIV_PLATFORM}" ]; then
            swiv_build_utility ${D}${FIRMWARE_DIR}/bl2-swiv.elf ${D}${FIRMWARE_DIR}/bl2.elf ${QCOM_FW_SWIV_PLATFORM}
            bl2_elf=${D}${FIRMWARE_DIR}/bl2-swiv.elf
        fi
        qtestsign -v6 tz -o ${D}${FIRMWARE_DIR}/bl2.mbn $bl2_elf
        rm -f ${D}${FIRMWARE_DIR}/bl2-swiv.elf
    fi
}

FILES:${PN} += "${FIRMWARE_DIR}/*.mbn"

# The SPL can't load an ELF, so split bl31.elf into its load segments for the FIT.
python qcom_tfa_split_bl31() {
    import hashlib
    import json
    import struct

    fwdir = d.getVar('D') + d.getVar('FIRMWARE_DIR')
    elf = os.path.join(fwdir, 'bl31.elf')
    with open(elf, 'rb') as f:
        data = f.read()
    if data[:6] != b'\x7fELF\x02\x01':
        bb.fatal('%s: not a little-endian ELF64' % elf)
    entry, phoff = struct.unpack_from('<QQ', data, 0x18)
    phentsize, phnum = struct.unpack_from('<HH', data, 0x36)

    loads = []
    for i in range(phnum):
        p_type, _, offset, vaddr, paddr, filesz, memsz = struct.unpack_from('<IIQQQQQ', data, phoff + i * phentsize)
        if p_type == 1 and filesz:
            loads.append((paddr, vaddr, memsz, data[offset:offset + filesz]))

    merged = []
    for paddr, vaddr, memsz, blob in sorted(loads):
        if merged and merged[-1]['load'] + len(merged[-1]['data']) == paddr:
            merged[-1]['data'] += blob
            merged[-1]['memsz'] = paddr + memsz - merged[-1]['load']
        else:
            merged.append({'load': paddr, 'vaddr': vaddr, 'memsz': memsz, 'data': blob})

    outdir = os.path.join(fwdir, 'bl31-segments')
    bb.utils.mkdirhier(outdir)
    segments = []
    for n, seg in enumerate(merged, 1):
        name = 'bl31_%d' % n
        with open(os.path.join(outdir, name + '.bin'), 'wb') as f:
            f.write(seg['data'])
        holds_entry = seg['load'] <= entry < seg['load'] + len(seg['data'])
        segments.append({
            'name': name,
            'file': name + '.bin',
            'load': '0x%08x' % seg['load'],
            'vaddr': '0x%08x' % seg['vaddr'],
            'entry': '0x%08x' % entry if holds_entry else None,
            'filesz': len(seg['data']),
            'memsz': seg['memsz'],
            'sha256': hashlib.sha256(seg['data']).hexdigest(),
        })
    if not any(s['entry'] for s in segments):
        bb.fatal('%s: no PT_LOAD segment holds the entry point 0x%08x' % (elf, entry))

    manifest = {
        'version': 1,
        'images': [{
            'name': 'bl31',
            'file': 'bl31.elf',
            'sha256': hashlib.sha256(data).hexdigest(),
            'arch': 'arm64',
            'os': 'arm-trusted-firmware',
            'entry_rule': 'containing',
            'entry': '0x%08x' % entry,
            'segments': segments,
        }],
    }
    with open(os.path.join(outdir, 'manifest.json'), 'w') as f:
        json.dump(manifest, f, indent=2)
        f.write('\n')
}
do_install[postfuncs] += "${@'qcom_tfa_split_bl31' if d.getVar('QCOM_UBOOT_SPL_FIT') == '1' else ''}"

FILES:${PN} += "${FIRMWARE_DIR}/bl31-segments"
