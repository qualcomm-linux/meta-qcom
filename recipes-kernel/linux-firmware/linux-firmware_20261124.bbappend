# Override the hawi ADSP and CDSP firmware blobs with newer builds than
# the ones bundled in this recipe's upstream SRCREV, without bumping that
# shared SRCREV (which would touch every chipset's firmware, not just
# hawi's).
#
# Remove this override once a linux-firmware SRCREV bump picks up
# matching or newer hawi ADSP/CDSP builds upstream.

FILESEXTRAPATHS:prepend := "${THISDIR}/linux-firmware:"

SRC_URI += " \
    file://adsp.mbn;subdir=hawi-override \
    file://adsp_dtb.mbn;subdir=hawi-override \
    file://cdsp.mbn;subdir=hawi-override \
    file://cdsp_dtb.mbn;subdir=hawi-override \
"

do_install:append() {
    install -m 0644 ${UNPACKDIR}/hawi-override/adsp.mbn ${D}${nonarch_base_libdir}/firmware/qcom/hawi/adsp.mbn
    install -m 0644 ${UNPACKDIR}/hawi-override/adsp_dtb.mbn ${D}${nonarch_base_libdir}/firmware/qcom/hawi/adsp_dtb.mbn
    install -m 0644 ${UNPACKDIR}/hawi-override/cdsp.mbn ${D}${nonarch_base_libdir}/firmware/qcom/hawi/cdsp.mbn
    install -m 0644 ${UNPACKDIR}/hawi-override/cdsp_dtb.mbn ${D}${nonarch_base_libdir}/firmware/qcom/hawi/cdsp_dtb.mbn
}
