SUMMARY = "libssc sensors stack for the target board"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

QCOM_SENSORS_REGISTRY_PACKAGE ?= "sensinghub-registry"

RDEPENDS:${PN} = " \
    fastrpc-sensors \
    libssc \
    ${QCOM_SENSORS_REGISTRY_PACKAGE} \
"
