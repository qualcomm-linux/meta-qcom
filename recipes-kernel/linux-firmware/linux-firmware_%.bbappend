# To make the layer pass yocto-check-layer only inherit update-alternatives when building for qualcomm
ALTERNATIVES_CLASS = ""
ALTERNATIVES_CLASS:qcom = "update-alternatives"

inherit_defer ${ALTERNATIVES_CLASS}

# firmware-ath6kl provides updated bdata.bin, which can not be accepted into main linux-firmware repo
ALTERNATIVE:${PN}-ath6k:qcom = "ar6004-hw13-bdata"
ALTERNATIVE_LINK_NAME[ar6004-hw13-bdata] = "${nonarch_base_libdir}/firmware/ath6k/AR6004/hw1.3/bdata.bin${@fw_compr_file_suffix(d)}"

# Deploy the QUP SE firmware uncompressed, so image_types_qcom can flash it to
# the qupfw partitions for the bootloader, which can not read xz or zst files.
DEPLOY_CLASS = ""
DEPLOY_CLASS:qcom = "deploy"

inherit_defer ${DEPLOY_CLASS}

# The deploy SBOM depends on the SPDX of the update-alternatives runtime
# dependencies, which differ between tunes, so this allarch recipe would no
# longer have one signature for all machines.
SPDX_DEPLOY_SBOM = "0"

do_deploy() {
    cd ${D}${firmwaredir}
    for fw in qcom/*/qupv3fw.elf${@fw_compr_file_suffix(d)}; do
        [ -e "$fw" ] || continue
        dest="${DEPLOYDIR}/linux-firmware/${fw%${@fw_compr_file_suffix(d)}}"
        install -d "$(dirname "$dest")"
        case "${@fw_compr_file_suffix(d)}" in
        .xz)  xz -dc < "$fw" > "$dest" ;;
        .zst) zstd -dc < "$fw" > "$dest" ;;
        *)    install -m 0644 "$fw" "$dest" ;;
        esac
    done
}

python () {
    if 'qcom' in d.getVar('OVERRIDES').split(':'):
        bb.build.addtask('do_deploy', 'do_build', 'do_install', d)
}
