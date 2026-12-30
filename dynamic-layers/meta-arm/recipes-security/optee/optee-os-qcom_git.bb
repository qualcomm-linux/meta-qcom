require optee-os-qcom.inc

PV = "4.11.0-qcom-20261209+g0ed4e2d+git"

SRC_TAG = "tag=qcom-next-4.11+g0ed4e2d-20261209"
SRC_URI = "git://github.com/qualcomm-linux/optee_os.git;protocol=https;name=optee;nobranch=1;${SRC_TAG}"
SRCREV_optee = "10359a900523d24e1783e55156bff985fda256cc"

# Not a release recipe, try our hardest to not pull this in implicitly
DEFAULT_PREFERENCE = "-1"
