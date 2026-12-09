DESCRIPTION = "CDT (Configuration Data Table) Firmware for Qualcomm Nord platforms"

SRC_URI = " \
    https://${CDT_ARTIFACTORY}/IQ10/cdt/ride-sx.zip;downloadfilename=nord-ride-sx_${PV}.zip;name=nord-ride-sx \
    https://${CDT_ARTIFACTORY}/IQ10/cdt/rrd.zip;downloadfilename=nord-rrd_${PV}.zip;name=nord-rrd \
    "
SRC_URI[nord-ride-sx.sha256sum] = "d95a02eb00ec656f140a6ab7a055020396120f07aaf128134a6b88598c1d2162"
SRC_URI[nord-rrd.sha256sum] = "8529dd5612e5f8d82335738f4f692d6b4d040f19680f282dcc75f0c56a1a3b08"

QCOM_CDT_SUBDIR = "nord"

include firmware-qcom-cdt-common.inc
