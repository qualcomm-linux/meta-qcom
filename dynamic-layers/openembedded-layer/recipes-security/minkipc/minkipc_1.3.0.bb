SUMMARY = "Qualcomm MinkIPC applications and library"
DESCRIPTION = " \
MINK ('Mink is Not a Kernel') is a capability-based security framework, \
which is a synchronous message passing facility based on the Object-Capability model, \
designed to facilitate secure communication between different domains. \
qteesupplicant service is designed for invocation dispatch and handling callbacks. \
"
HOMEPAGE = "https://github.com/qualcomm/minkipc.git"
SECTION = "devel"

LICENSE = "BSD-2-Clause AND BSD-3-Clause AND GPL-2.0-only"

inherit cmake systemd pkgconfig

SRC_URI = "git://github.com/qualcomm/minkipc.git;branch=main;protocol=https;tag=v${PV};name=minkipc \
           git://github.com/OP-TEE/optee_client.git;branch=master;protocol=https;tag=4.0.0;name=opteec;destsuffix=${BPN}-${PV}/optee-client/optee_client \
           git://github.com/OP-TEE/optee_test.git;branch=master;protocol=https;tag=4.0.0;name=opteet;destsuffix=${BPN}-${PV}/optee-test/optee_test \
           file://0001-xtest-Remove-regression-suite-from-default-test-suit.patch;patchdir=optee-test/optee_test \
           file://0002-xtest-pkcs11-Stub-the-test-cases-inapplicable-for-QT.patch;patchdir=optee-test/optee_test \
           file://0003-test-pkcs11-Fix-static-initialization-issue-caused-b.patch;patchdir=optee-test/optee_test \
           file://0001-xtest-pkcs11-keep-the-X.509-subject-and-issuer-names.patch;patchdir=optee-test/optee_test \
           file://0004-xtest-pkcs11-skip-tests-1003-and-1027-if-no-openssl.patch;patchdir=optee-test/optee_test \
           file://0005-xtest-pkcs11-fix-false-positive-error-report-on-CKR_HOST_MEMORY.patch;patchdir=optee-test/optee_test \
           file://0006-xtest-pkcs11_1000.c-Test-support-of-object-checksum-value-computation.patch;patchdir=optee-test/optee_test \
           file://0007-xtest-pkcs11_1001-Test-CK_UNAVAILABLE_INFORMATION-output-value.patch;patchdir=optee-test/optee_test \
           file://0008-xtest-pkcs11_1005-Test-AES-GCM-support-flag.patch;patchdir=optee-test/optee_test \
           file://0009-xtest-pkcs11_1030-Test-AES-GCM-processing.patch;patchdir=optee-test/optee_test \
           file://0010-xtest-pkcs11_1006-Test-AES-GCM-mode-flag.patch;patchdir=optee-test/optee_test \
           "

LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=2b1366ebba1ebd9ae25ad19626bbca93 \
                    file://optee-client/optee_client/LICENSE;md5=69663ab153298557a59c67a60a743e5b \
                    file://optee-test/optee_test/LICENSE.md;md5=daa2bcccc666345ab8940aab1315a4fa"

SRCREV_minkipc = "a99e537a9ccdd1e140417537816028002bf2e996"
SRCREV_opteec = "acb0885c117e73cb6c5c9b1dd9054cb3f93507ee"
SRCREV_opteet = "1c3d6be5eaa6174e3dbabf60928d15628e39b994"

SRCREV_FORMAT = "minkipc_opteec_opteet"

DEPENDS += "qcbor qcomtee mink-idl-compiler-native glib-2.0"

EXTRA_OECMAKE = " \
    -DBUILD_UNITTEST=ON \
    -DMINKIDLC_BIN_DIR=${STAGING_BINDIR_NATIVE} \
    -DSYSTEMD_UNIT_DIR=${systemd_unitdir}/system \
    -DUDEV_DIR=${nonarch_libdir}/udev/rules.d \
    -DMINKIPC_LIBEXEC_DIR=${base_bindir} \
    -DTA_DIR=${nonarch_base_libdir}/qtee-tas \
"

PACKAGE_BEFORE_PN += "${PN}-qteesupplicant"

SYSTEMD_PACKAGES = "${PN}-qteesupplicant"
SYSTEMD_SERVICE:${PN}-qteesupplicant = "qteesupplicant.service sfsconfig.service"

FILES:${PN}-qteesupplicant = "${bindir}/qtee_supplicant \
                              ${nonarch_libdir}/udev/rules.d/99-qcomtee-udev.rules \
                              ${base_bindir}/sfs_config \
                              ${libdir}/qtee-supplicant/*.so.* \
"

FILES:${PN}-dev += "${libdir}/qtee-supplicant/*.so"

RDEPENDS:${PN}-qteesupplicant = "${PN}"
RRECOMMENDS:${PN}-qteesupplicant = "mount-tee-partition"
RRECOMMENDS:${PN} = "packagegroup-qtee-tas"
