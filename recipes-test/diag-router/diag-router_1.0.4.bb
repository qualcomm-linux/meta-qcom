SUMMARY = "Prebuilt Qualcomm diagnostic router application"
DESCRIPTION = "Prebuilt routing application for diagnostic traffic"
LICENSE = "LicenseRef-LICENSE.qcom-2"
LIC_FILES_CHKSUM = "file://usr/share/doc/diag-router/LICENSE.QCOM-2.txt;md5=165287851294f2fb8ac8cbc5e24b02b0"

SRC_URI = "https://softwarecenter.qualcomm.com/nexus/generic/software/chip/component/core-technologies.qclinux.0.0/${PBT_BUILD_DATE}/prebuilt_yocto/diag-router_15.0+really${PV}_armv8a.tar.gz"

PBT_BUILD_DATE = "261228"
SRC_URI[sha256sum] = "857ccc43d89b4aa0a72e26c25be61931054e3c0b8186524b315641eb60eb979f"

S = "${UNPACKDIR}"

DEPENDS += "glib-2.0 qrtr"
RPROVIDES:${PN} = "virtual-diag-router"
RCONFLICTS:${PN} = "diag"

# This package is currently only used and tested on ARMv8 (aarch64) machines.
# Therefore, builds for other architectures are not necessary and are explicitly excluded.
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

do_install() {
    install -d ${D}${bindir}

    # Install binaries
    install -m 0755 ${S}/usr/bin/* ${D}${bindir}/
}
