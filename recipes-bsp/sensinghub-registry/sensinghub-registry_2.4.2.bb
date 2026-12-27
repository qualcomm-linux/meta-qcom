SUMMARY = "Sensors registry configuration for Qualcomm boards"
DESCRIPTION = "Sensors firmware configuration files from the Qualcomm \
Sensing Hub project, installed into the per-board directories used by the \
FastRPC sensors PD daemon."
HOMEPAGE = "https://github.com/qualcomm/sensinghub"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=9701d0ef17353f1d05d7b74c8712ebbd"

SRC_URI = "git://github.com/qualcomm/sensinghub.git;protocol=https;branch=main;tag=v${PV}"
SRCREV = "32d44975332769f62cd6ce068a4a3add66f324e3"

inherit allarch

REGDIR = "${S}/config/registry/default"
QCOMDIR = "${datadir}/qcom"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

# install_board <board dir> <sensinghub SoC dir> <sns_reg_config>
install_board() {
    dst=${D}${QCOMDIR}/$1/sensors
    install -d $dst/config
    install -m 0644 $3 $dst/sns_reg_config
    install -m 0644 ${REGDIR}/sns_reg_version $dst/sns_reg_version
    install -m 0644 ${REGDIR}/sensors/$2/*.json $dst/config/
    for f in ${D}${QCOMDIR}/sensors/config/*.json; do
        ln -sr $f $dst/config/
    done
}

# install_socinfo <board dir> <name> [<value>]
install_socinfo() {
    install -d ${D}${QCOMDIR}/$1/socinfo
    printf "%s" "$3" > ${D}${QCOMDIR}/$1/socinfo/$2
    chmod 0644 ${D}${QCOMDIR}/$1/socinfo/$2
}

do_install() {
    install -d ${D}${QCOMDIR}/sensors/config
    install -m 0644 ${REGDIR}/sensors/common/*.json ${D}${QCOMDIR}/sensors/config/

    install_board qcm2290/Thundercomm/RB1 qrbx210 ${REGDIR}/sensors/common/sns_reg_config
    install_socinfo qcm2290/Thundercomm/RB1 hw_platform QRD
    install_socinfo qcm2290/Thundercomm/RB1 soc_id 524

    install_board qrb4210/Thundercomm/RB2 qrbx210 ${REGDIR}/sensors/common/sns_reg_config
    install_socinfo qrb4210/Thundercomm/RB2 hw_platform QRD
    install_socinfo qrb4210/Thundercomm/RB2 soc_id 523

    # Keep the registry where the FastRPC daemon stores it
    sed -e 's|=/var/cache/sensors/registry/|=/mnt/vendor/persist/sensors/registry/|' \
        -e 's|=/readwrite/sensors/registry/|=/mnt/vendor/persist/sensors/registry/|' \
        ${REGDIR}/sensors/qcm6490/sns_reg_config > ${WORKDIR}/sns_reg_config.qcm6490
    install_board qcm6490/Thundercomm/RB3gen2 qcm6490 ${WORKDIR}/sns_reg_config.qcm6490
    # Both navigation mezzanine IMU configs match the same board subtypes,
    # so the later rev2 one wins, but its axes are wrong for the mezzanine.
    rm ${D}${QCOMDIR}/qcm6490/Thundercomm/RB3gen2/sensors/config/qcm6490_rbx_navmez_rev2_icm4x6xx_0.json

    install_board sm8250/Thundercomm/RB5 qrb5165 ${REGDIR}/sensors/common/sns_reg_config
    install_socinfo sm8250/Thundercomm/RB5 hw_platform QRD
    install_socinfo sm8250/Thundercomm/RB5 soc_id 455
    install_socinfo sm8250/Thundercomm/RB5 persist.vendor.sensors.enable.ifb
    install_socinfo sm8250/Thundercomm/RB5 persist.vendor.sensors.enable.NavMezzCard
}

SENSINGHUB_BOARDS = " \
    thundercomm-rb1:qcm2290/Thundercomm/RB1 \
    thundercomm-rb2:qrb4210/Thundercomm/RB2 \
    thundercomm-rb3gen2:qcm6490/Thundercomm/RB3gen2 \
    thundercomm-rb5:sm8250/Thundercomm/RB5 \
"

python () {
    pn = d.getVar('PN')
    for entry in d.getVar('SENSINGHUB_BOARDS').split():
        name, path = entry.split(':')
        pkg = '%s-%s' % (pn, name)
        d.appendVar('PACKAGES', ' ' + pkg)
        d.setVar('FILES:' + pkg, '${QCOMDIR}/%s/sensors ${QCOMDIR}/%s/socinfo' % (path, path))
        d.setVar('RDEPENDS:' + pkg, '%s-common' % pn)
        d.appendVar('RDEPENDS:' + pn, ' ' + pkg)
}

PACKAGES = "${PN} ${PN}-common"
FILES:${PN}-common = "${QCOMDIR}/sensors"

# Pulls the configuration of all the boards
FILES:${PN} = ""
ALLOW_EMPTY:${PN} = "1"
