HOMEPAGE = "https://github.com/qualcomm/fastrpc"
SUMMARY = "Qualcomm FastRPC applications and library"
SECTION = "devel"

LICENSE = "BSD-3-Clause AND BSD-1-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=b67986b6880754696d418dbaa2cf51d1 \
                    file://inc/uthash.h;beginline=1;endline=23;md5=631f7c791a1dd4295cc46ca38c9c0540"
DEPENDS = "libbsd libyaml"

SRCREV = "84e3eff90ab902b39ec07eb1b4a87d796b507fcc"
SRC_URI = "\
    git://github.com/qualcomm/fastrpc.git;branch=main;protocol=https;tag=v${PV} \
    file://run-ptest \
    file://0001-apps_std-fall-back-to-shared-DSP-family-directory-fo.patch \
    file://0002-fastrpc-include-limits.h-in-fastrpc_config_parser.h.patch \
    file://0003-fastrpc-expose-the-board-directory-to-listeners.patch \
    file://0004-fastrpc-add-a-separate-listener-for-the-sensors-PD.patch \
    file://0005-fastrpc-add-the-sns_registry-skel-for-sensors-firmwa.patch \
    file://0006-fastrpc-let-listeners-remap-apps_std-file-names.patch \
    file://0007-fastrpc-serve-sensors-firmware-paths-from-the-board-.patch \
    file://0008-fastrpc-generate-the-sensors-json.lst-from-the-board.patch \
    file://0009-fastrpc-report-a-missing-sensors-PD-as-unsupported.patch \
    file://0010-fastrpc-start-the-sensors-PD-daemon.patch \
"

inherit autotools systemd ptest pkgconfig useradd

EXTRA_OECONF += "\
    --with-systemdsystemunitdir=${systemd_system_unitdir} \
    --with-udevrulesdir=${nonarch_base_libdir}/udev/rules.d \
    --with-sysusersdir=${nonarch_libdir}/sysusers.d \
"

SYSTEMD_SERVICE:${PN} = " \
    adsprpcd.service \
    adsprpcd_audiopd.service \
    cdsprpcd.service \
    cdsp1rpcd.service \
    gdsp0rpcd.service \
    gdsp1rpcd.service \
    sdsprpcd.service \
"

do_install:append() {
    install -d ${D}${datadir}/qcom/
}

FILES:${PN} += " \
    ${libdir}/libadsp_default_listener.so \
    ${libdir}/libcdsp_default_listener.so \
    ${libdir}/libsdsp_default_listener.so \
    ${libdir}/libadsprpc.so \
    ${libdir}/libcdsprpc.so \
    ${libdir}/libsdsprpc.so \
    ${datadir}/qcom/ \
    ${nonarch_base_libdir}/udev/rules.d/60-fastrpc.rules \
    ${nonarch_libdir}/sysusers.d/fastrpc.conf \
"

FILES:${PN}-dev:remove = "${FILES_SOLIBSDEV}"

RDEPENDS:${PN} += "acl"

RDEPENDS:${PN}-ptest += "${PN}-tests"

# We need to include lib*dsprpc.so into fastrpc for compatibility with Hexagon SDK
INSANE_SKIP:${PN} = "dev-so"
INSANE_SKIP:${PN}-sensors = "dev-so"

PACKAGE_BEFORE_PN += "${PN}-tests ${PN}-sensors"

FILES:${PN}-tests += " \
    ${bindir}/fastrpc-healthcheck \
    ${bindir}/fastrpc_test \
    ${libdir}/fastrpc_test/*.so \
    ${datadir}/fastrpc_test \
"

SUMMARY:${PN}-sensors = "FastRPC daemons serving the Qualcomm sensors firmware"
FILES:${PN}-sensors = " \
    ${systemd_system_unitdir}/adsprpcd_sensorspd.service \
    ${systemd_system_unitdir}/sdsprpcd_sensorspd.service \
    ${nonarch_base_libdir}/udev/rules.d/61-fastrpc-sensorspd.rules \
    ${libdir}/lib*_sensorspd_listener.so* \
"
RDEPENDS:${PN}-sensors = "${PN}"
# qcom-sensors-binaries runs its own daemon (sscrpcd) on the sensors PD
RCONFLICTS:${PN}-sensors = "qcom-sensors-binaries"

USERADD_PACKAGES = "${PN}"
GROUPADD_PARAM:${PN} = "--system fastrpc"

# Tests specific packages are including prebuilt test libraries
INSANE_SKIP:${PN}-tests += "arch libdir ldflags"

# This package is currently only used and tested on ARMv8 (aarch64) machines.
# Therefore, builds for other architectures are not necessary and are explicitly excluded.
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"
