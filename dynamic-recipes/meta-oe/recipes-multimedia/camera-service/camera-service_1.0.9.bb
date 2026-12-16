SUMMARY = "Qualcomm Linux Embedded Camera Service"
DESCRIPTION = "Qualcomm Linux Embedded Camera Service with client and server modules."
LICENSE = "Apache-2.0 AND BSD-3-Clause AND BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = " \
    file://LICENSE.txt;md5=2998c54c288b081076c9af987bdf4838 \
    file://NOTICE;md5=11e2de45cf2f4bde0c987483e3136a6e \
    file://include/system/camera_metadata.h;beginline=2;endline=14;md5=4b6e71cfc04d07d3e216a548d13a5ebd \
"

HOMEPAGE = "https://github.com/qualcomm/camera-service"

SRC_URI = "git://github.com/qualcomm/camera-service;protocol=https;nobranch=1;tag=${PV}"

SRCREV = "5ef4cb390bacb6d338e6c16bded26a95107f6f07"

# Limit this recipe to ARMv8 (aarch64) only, because it depends
# on camxcommon-headers which is explicitly restricted to ARMv8 (aarch64).
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

REQUIRED_DISTRO_FEATURES = "systemd"

inherit cmake pkgconfig systemd features_check

DEPENDS += "\
    camxcommon-headers \
    gtest \
    protobuf \
    protobuf-native \
    systemd \
"

SYSTEMD_SERVICE:${PN} = "qti-cam-server.service"

# Split the recipe output into logical subpackages.
PACKAGE_BEFORE_PN = " \
    ${PN}-common \
    ${PN}-client \
    ${PN}-server-lib \
    ${PN}-server-lib-kodiak \
"

# Common libraries used by server and client
FILES:${PN}-common = " \
    ${libdir}/libqmmf_camera_metadata.so.* \
    ${libdir}/libqmmf_config.so.* \
    ${libdir}/libqmmf_proto.so.* \
    ${libdir}/libqmmf_utils.so.* \
"

# Client libraries.
FILES:${PN}-client += " \
    ${libdir}/libqmmf_recorder_client.so.* \
"

# Server libraries (generic variant).
FILES:${PN}-server-lib = " \
    ${libdir}/libqmmf_camera_adaptor.so.* \
    ${libdir}/libqmmf_memory_interface.so.* \
    ${libdir}/libqmmf_recorder_service.so.* \
"

# Server libraries for the "kodiak" variant.
FILES:${PN}-server-lib-kodiak = " \
    ${libdir}/libqmmf_camera_adaptor_kodiak.so.* \
    ${libdir}/libqmmf_memory_interface_kodiak.so.* \
    ${libdir}/libqmmf_recorder_service_kodiak.so.* \
"

# Add runtime deps since the server dlopens the recorder service library
RDEPENDS:${PN} += " \
    ${PN}-server-lib \
    ${PN}-server-lib-kodiak \
"

# Add camx libraries as runtime deps since they are dlopened
RDEPENDS:${PN}-server-lib += "packagegroup-qcom-camxlib"
RDEPENDS:${PN}-server-lib-kodiak += "camxlib-kodiak"

# Preserve ${PN} naming to avoid ambiguity in package identification.
DEBIAN_NOAUTONAME:${PN}-client = "1"
