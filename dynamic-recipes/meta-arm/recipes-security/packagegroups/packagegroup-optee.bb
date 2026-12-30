SUMMARY = "Packages for the OP-TEE support"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RRECOMMENDS:${PN} = " \
    ${@bb.utils.contains('MACHINE_FEATURES', 'optee', 'optee-os-tadevkit-qcom optee-os-qcom-ta optee-client optee-test', '', d)} \
"
