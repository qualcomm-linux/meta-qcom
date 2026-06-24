SUMMARY = "Camxmetadata library"
DESCRIPTION = "The camx metadata provide system for managing camera capabilities \
and setting This recipe provides the AOSP camera metadata library build for Linux"

HOMEPAGE = "https://github.com/qualcomm-linux/camx-metadata"
LICENSE = "Apache-2.0 AND BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=9d0e7af0ecbaad8dd37fac677a1f9411 \
                    file://LICENSES/Apache-2.0.txt;md5=3b83ef96387f14655fc854ddc3c6bd57"

SRCREV = "b7289e5b88ccb9ef672883a2e31ef2a045f6a8d2"
SRC_URI = "git://github.com/qualcomm-linux/camx-metadata.git;protocol=https;branch=main;tag=v${PV}"

inherit cmake
