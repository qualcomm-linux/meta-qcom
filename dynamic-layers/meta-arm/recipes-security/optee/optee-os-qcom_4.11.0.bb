require optee-os-qcom.inc

PV = "4.11.y-qcom-20261230+g0ed4e2d+git"

SRC_TAG = "tag=qcom-4.11.y+g0ed4e2d-20261230"
SRC_URI = "git://github.com/qualcomm-linux/optee_os.git;protocol=https;name=optee;nobranch=1;${SRC_TAG}"
SRCREV_optee = "2166313e8d4540a9fe1745272d37073ab6c14eee"

