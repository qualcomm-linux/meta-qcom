SUMMARY = "Keep the RT CPU out of deep idle states"
DESCRIPTION = "systemd-tmpfiles configuration that disables the deep \
cpuidle states (state1 and up) of the CPUs in QCOM_RT_CPU at boot. The RT \
CPU then wakes up without idle exit latency, while the other CPUs keep \
their idle states."
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

inherit features_check
REQUIRED_DISTRO_FEATURES = "systemd"

INHIBIT_DEFAULT_DEPS = "1"

# QCOM_RT_CPU comes from the machine configuration
COMPATIBLE_MACHINE = "(qcom)"
PACKAGE_ARCH = "${MACHINE_ARCH}"

S = "${UNPACKDIR}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    conf=${D}${nonarch_libdir}/tmpfiles.d/qcom-rt-cpuidle.conf
    install -d $(dirname $conf)
    : > $conf
    for range in $(echo "${QCOM_RT_CPU}" | tr ',' ' '); do
        for cpu in $(seq ${range%-*} ${range#*-}); do
            echo "w /sys/devices/system/cpu/cpu$cpu/cpuidle/state[1-9]*/disable - - - - 1" >> $conf
        done
    done
}

PACKAGES = "${PN}"

FILES:${PN} = "${nonarch_libdir}/tmpfiles.d/qcom-rt-cpuidle.conf"
