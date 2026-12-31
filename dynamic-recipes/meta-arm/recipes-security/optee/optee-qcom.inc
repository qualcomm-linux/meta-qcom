COMPATIBLE_MACHINE = "qcm6490|qcs9100|nord|shikra"

OPTEEMACHINE:nord = "qcom-nord"
OPTEEMACHINE:qcm6490 = "qcom-kodiak"
OPTEEMACHINE:qcs9100 = "qcom-lemans"
OPTEEMACHINE:shikra = "qcom-shikra"

OPTEE_DEPLOY ?= "optee"
OPTEE_DEPLOY:nord = "optee-nord"
OPTEE_DEPLOY:qcm6490 = "optee-kodiak"
OPTEE_DEPLOY:qcs9100 = "optee-lemans"
OPTEE_DEPLOY:shikra = "optee-shikra"
