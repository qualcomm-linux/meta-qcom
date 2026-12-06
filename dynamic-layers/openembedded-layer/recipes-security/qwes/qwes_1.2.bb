SUMMARY = "Prebuilt Qualcomm Wireless Edge Services binaries, setup scripts and utility application"
DESCRIPTION = "Qualcomm Wireless Edge Services provide a suite of features Platform feature management, \
device attestation and secure provisioning. This recipe includes the daemon and scripts which setup \
the store and optionally load QcWES TA to provide these features."

LICENSE = "LicenseRef-LICENSE.qcom-2"
LIC_FILES_CHKSUM = "file://usr/share/doc/${BPN}/LICENSE.qcom-2;md5=165287851294f2fb8ac8cbc5e24b02b0"

PBT_BUILD_DATE = "261130"

# The tarball name is fixed by the publisher and does not follow the recipe
# version, so it cannot be derived from ${PV}.
SRC_URI = "https://softwarecenter.qualcomm.com/nexus/generic/software/chip/component/sec-userspace.qclinux.0.0/${PBT_BUILD_DATE}/prebuilt_yocto_master/qwes_1.0_armv8-2a.tar.gz"
SRC_URI[sha256sum] = "974e735ece2cedd1879988f0fd7c60f09c1879e45bc49f121b940b19adb62bde"

S = "${UNPACKDIR}"

inherit systemd

DEPENDS += "curl minkipc qmi-framework glibc"

# The prebuilt targets armv8.2-a (it uses LSE atomics) and ships trusted
# applications only for these SoCs.
COMPATIBLE_MACHINE = "qcm6490|qcs615|qcs8300|qcs9100"

PACKAGES += "${PN}-ta"

SYSTEMD_SERVICE:${PN} = "qwesd.service"

do_install() {
    install -d ${D}${bindir}
    install -d ${D}${systemd_system_unitdir}
    install -d ${D}${docdir}/${BPN}
    install -d ${D}${nonarch_base_libdir}/qtee-tas

    # Install binaries
    install -m 0755 ${S}/usr/bin/* ${D}${bindir}/
    install -m 0644 ${S}/usr/lib/systemd/system/qwesd.service ${D}${systemd_system_unitdir}/qwesd.service
    install -m 0644 ${S}/usr/share/doc/${BPN}/NOTICE.txt ${D}${docdir}/${BPN}
    install -m 0644 ${S}/usr/share/doc/${BPN}/LICENSE.qcom-2 ${D}${docdir}/${BPN}
    cp -R ${S}/lib/qtee-tas/* ${D}${nonarch_base_libdir}/qtee-tas/
}

FILES:${PN}-ta += "${nonarch_base_libdir}/qtee-tas"
RDEPENDS:${PN} = "${PN}-ta"
INSANE_SKIP:${PN}-ta += "arch"
