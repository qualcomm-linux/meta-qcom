SUMMARY = "QTEE Trusted Applications applicable to the current machine"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

QTEE_TAS_PACKAGES = " \
    qtee-tas-glymur \
    qtee-tas-hamoa \
    qtee-tas-kaanapali \
    qtee-tas-mahua \
    qtee-tas-nord \
    qtee-tas-purwa \
    qtee-tas-qcm2290 \
    qtee-tas-qcm6490 \
    qtee-tas-qcs615 \
    qtee-tas-qcs8300 \
    qtee-tas-qcs9100 \
    qtee-tas-shikra \
    qtee-tas-sm8750 \
"

def qtee_tas_rdepends(d):
    # qcom-armv8a covers multiple SoCs with a single kernel/rootfs build and
    # has no single SOC_FAMILY, so pull in every qtee-tas-<family> package.
    if d.getVar('MACHINE') == 'qcom-armv8a':
        return d.getVar('QTEE_TAS_PACKAGES') or ''
    package = 'qtee-tas-' + (d.getVar('SOC_FAMILY') or '')
    return bb.utils.contains('QTEE_TAS_PACKAGES', package, package, '', d)

RDEPENDS:${PN} = "${@qtee_tas_rdepends(d)}"
