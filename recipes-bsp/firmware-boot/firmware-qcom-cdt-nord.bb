DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm Nord platforms"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/IQ10/cdt/ride-sx.zip;downloadfilename=nord-ride-sx_${PV}.zip;name=nord-ride-sx \
    https://${CDT_ARTIFACTORY}/IQ10/cdt/rrd.zip;downloadfilename=nord-rrd_${PV}.zip;name=nord-rrd \
    "
SRC_URI[nord-ride-sx.sha256sum] = "d95a02eb00ec656f140a6ab7a055020396120f07aaf128134a6b88598c1d2162"
SRC_URI[nord-rrd.sha256sum] = "c5a7ea82ae6f134713a9bc14851005c2820057c1e7df78a057058b6dda20e40f"

QCOM_CDT_SUBDIR = "nord"

# rrd.zip ships its rrd/ directory as read-only (0555), which breaks
# rm_work and re-unpacking; make the unpacked tree owner-writable.
do_unpack[postfuncs] += "fix_cdt_unpack_perms"
fix_cdt_unpack_perms() {
    chmod -R u+w ${UNPACKDIR}
}

include firmware-qcom-cdt-common.inc
