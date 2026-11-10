SUMMARY = "Qualcomm Sensing hub library"
DESCRIPTION = "Userspace libraries that provides interface to interact with Qualcomm Sensing Hub"
HOMEPAGE = "https://github.com/qualcomm/sensinghub"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=9701d0ef17353f1d05d7b74c8712ebbd"

SRCREV = "32d44975332769f62cd6ce068a4a3add66f324e3"

SRC_URI = "git://github.com/qualcomm/sensinghub.git;protocol=https;branch=main;tag=v${PV}"

DEPENDS = "protobuf protobuf-native glib-2.0 nanopb-runtime nanopb-generator-native qmi-framework fastrpc"

inherit autotools pkgconfig systemd

EXTRA_OECONF = " \
    --enable-versioned-lib \
    --with-qmi-oss \
	--with-systemd-unitdir=${systemd_system_unitdir} \
    --with-qmi=${STAGING_INCDIR}/qmi_framework \
    --with-fastrpc-includes=${STAGING_INCDIR}/fastrpc \
"

SYSTEMD_SERVICE:${PN} = "sensors.qti.service"

do_install:append() {
    install -d ${D}${nonarch_libdir}/tmpfiles.d
    install -m 0644 ${S}/services/sensorsdaemon/sensors_rfs.conf ${D}${nonarch_libdir}/tmpfiles.d/sensors_rfs.conf

    install -d ${D}${nonarch_base_libdir}/firmware/qcom/shikra
    ln -sf ${sysconfdir}/sensors ${D}${nonarch_base_libdir}/firmware/qcom/shikra/sensors
}

FILES:${PN} += " \
    ${nonarch_libdir}/tmpfiles.d/sensors_rfs.conf \
    ${nonarch_base_libdir}/firmware/qcom/shikra/sensors \
"

# This package is currently only used and tested on ARMv8 (aarch64) machines.
# Therefore, builds for other architectures are not necessary and are explicitly excluded.
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"
