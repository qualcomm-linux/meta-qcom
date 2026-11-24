PLATFORM = "hamoa"
PBT_BUILD_DATE = "261206"

require common.inc

SRC_URI[camxlib.sha256sum] = "265f0e5e87426037deec840d4e61bc730067388b0cb6708fc3a7fc0397823a0a"
SRC_URI[camx.sha256sum] = "339180022d296486bf3d502934186f380f894d4af85f296de5634dfd3390bc87"
SRC_URI[chicdk.sha256sum] = "b1dcdcdd18d50f49f0658aa25f922b9c7130642a0045eddf35417281ea432468"
SRC_URI[camxcommon.sha256sum] = "f30ca32c23cd9d3210cd2f30776ed8a7c90914c7495c0826de1692fb9f30a43c"
SRC_URI[camxtest.sha256sum] = "690e1e55d9fb64af042bbe583b28b838e2ab4b07d6581630f6d13097805c525e"

DEPENDS += "opencv4 userspace-resource-manager"

CAMXLIB_SKEL_SOCS = "x1e80100 glymur"
require camxlib-skel.inc
