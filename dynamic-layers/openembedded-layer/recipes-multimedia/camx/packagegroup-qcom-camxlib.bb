SUMMARY = "CamX libraries for the target SoC"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

# Unset on machines that do not include qcom-common.inc
QCOM_CAMXLIB_PACKAGE ??= ""

RDEPENDS:${PN} = "${QCOM_CAMXLIB_PACKAGE}"
