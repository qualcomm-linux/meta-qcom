# FIT_DTB_COMPATIBLE overrides for linux-qcom kernel variants.
#
# Extends fit-dtb-compatible.inc with entries whose combos include overlays
# from LINUX_QCOM_KERNEL_DEVICETREE (overlays not available in linux-yocto).
# Loaded automatically for linux-qcom* kernels via LINUX_QCOM_FIT_DTB_COMPATIBLE
# in dtb-fit-image.bbclass; the base file is not loaded separately.
#
# A key that also exists in the base file will be overridden here because
# BitBake applies last-write-wins for flag variables, and this file is
# included after fit-dtb-compatible.inc.
#
# Syntax:
# FIT_DTB_COMPATIBLE[<compatible-encoded>] = "<dtb-stem> [<overlay-stem> [<overlay-stem>...]]"
#
# <compatible-encoded> is the DT compatible string with every comma replaced
# by an underscore (BitBake flag names cannot contain commas).

require conf/machine/include/fit-dtb-compatible.inc

# ---------- hamoa  ----------
FIT_DTB_COMPATIBLE[qcom_hamoa-evk-staging] = "hamoa-iot-evk hamoa-evk-staging hamoa-staging"
FIT_DTB_COMPATIBLE[qcom_hamoa-evk-camx] = "hamoa-iot-evk hamoa-evk-camx"
FIT_DTB_COMPATIBLE[qcom_hamoa-evk-camx-staging] = "hamoa-iot-evk hamoa-evk-camx hamoa-staging"
FIT_DTB_COMPATIBLE[qcom_hamoa-evk-camx-el2kvm] = "hamoa-iot-evk hamoa-evk-camx x1-el2 hamoa-camx-el2"

# ---------- purwa -----------
FIT_DTB_COMPATIBLE[qcom_purwa-evk-staging] = "purwa-iot-evk purwa-evk-staging purwa-staging"
FIT_DTB_COMPATIBLE[qcom_purwa-evk-camx] = "purwa-iot-evk purwa-evk-camx"
FIT_DTB_COMPATIBLE[qcom_purwa-evk-camx-staging] = "purwa-iot-evk purwa-evk-camx purwa-staging"
FIT_DTB_COMPATIBLE[qcom_purwa-evk-camx-el2kvm] = "purwa-iot-evk purwa-evk-camx x1-el2 purwa-camx-el2"
FIT_DTB_COMPATIBLE[qcom_purwa-evk-camx-el2kvm-staging] = "purwa-iot-evk purwa-evk-camx x1-el2 purwa-camx-el2 purwa-staging"

# ---------- lemans ----------

# Add entries for combinations whose overlays are available only in
# LINUX_QCOM_KERNEL_DEVICETREE. Move these to fit-dtb-compatible.inc once
# the overlays are available in linux-yocto.

FIT_DTB_COMPATIBLE[qcom_qcs9075-iot] = \
    "lemans-evk lemans-evk-camera-csi1-imx577 lemans-el2 lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-el2gh] = \
    "lemans-evk lemans-evk-camera-csi1-imx577 lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-staging] = \
    "lemans-evk lemans-evk-camera-csi1-imx577 lemans-staging lemans-el2 lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-el2gh-staging] = \
    "lemans-evk lemans-evk-camera-csi1-imx577 lemans-staging lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-camx] = \
    "lemans-evk lemans-evk-camx lemans-el2 lemans-camx-el2 lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-camx-staging] = \
    "lemans-evk lemans-evk-camx lemans-el2 lemans-camx-el2 lemans-staging lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-el2gh-camx] = \
    "lemans-evk lemans-evk-camx lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-el2gh-camx-staging] = \
    "lemans-evk lemans-evk-camx lemans-staging lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-el2 lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-el2gh] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-staging] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-staging lemans-el2 lemans-evk-staging lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-el2gh-staging] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-staging lemans-evk-staging lemans-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-emmc] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-el2 lemans-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-el2gh-emmc] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-staging-emmc] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-staging lemans-el2 lemans-evk-staging lemans-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype1-el2gh-staging-emmc] = \
    "lemans-evk lemans-evk-ifp-mezzanine lemans-staging lemans-evk-staging lemans-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3] = \
    "lemans-draco-evk lemans-el2"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-el2gh] = \
    "lemans-draco-evk"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-el2gh-staging] = \
    "lemans-draco-evk lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-staging] = \
    "lemans-draco-evk lemans-el2 lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-camx] = \
    "lemans-draco-evk lemans-draco-evk-camx lemans-el2 lemans-camx-el2"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-el2gh-camx] = \
    "lemans-draco-evk lemans-draco-evk-camx"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-el2gh-camx-staging] = \
    "lemans-draco-evk lemans-draco-evk-camx lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9075-iot-subtype3-camx-staging] = \
    "lemans-draco-evk lemans-draco-evk-camx lemans-el2 lemans-camx-el2 lemans-staging"

FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-el2gh] = "qcs9100-ride"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-el2gh-staging] = \
    "qcs9100-ride lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam] = \
    "qcs9100-ride lemans-el2"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-staging] = \
    "qcs9100-ride lemans-el2 lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-camx] = \
    "qcs9100-ride sa8775p-ride-camx"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-camx-staging] = \
    "qcs9100-ride sa8775p-ride-camx lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0-el2gh] = "qcs9100-ride-r3"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0-el2gh-staging] = \
    "qcs9100-ride-r3 lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0] = \
    "qcs9100-ride-r3 lemans-el2"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0-staging] = \
    "qcs9100-ride-r3 lemans-el2 lemans-staging"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0-camx] = \
    "qcs9100-ride-r3 sa8775p-ride-camx"
FIT_DTB_COMPATIBLE[qcom_qcs9100-qam-r2.0-camx-staging] = \
    "qcs9100-ride-r3 sa8775p-ride-camx lemans-staging"

# ---------- monaco ----------

# Add entries for combinations whose overlays are available only in
# LINUX_QCOM_KERNEL_DEVICETREE. Move these to fit-dtb-compatible.inc once
# the overlays are available in linux-yocto.

FIT_DTB_COMPATIBLE[qcom_qcs8275-iot] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-emmc] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-emmc] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-staging] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-staging monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-staging-emmc] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-staging monaco-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-staging] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-staging monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-staging-emmc] = \
    "monaco-evk monaco-evk-camera-imx577 monaco-staging monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-camx] = "monaco-evk monaco-evk-camx monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-camx-emmc] = "monaco-evk monaco-evk-camx monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-camx-staging] = \
    "monaco-evk monaco-evk-camx monaco-staging monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-el2gh-camx-staging-emmc] = \
    "monaco-evk monaco-evk-camx monaco-staging monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-camx] = \
    "monaco-evk monaco-evk-camx monaco-el2 monaco-camx-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-camx-emmc] = \
    "monaco-evk monaco-evk-camx monaco-el2 monaco-camx-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-camx-staging] = \
    "monaco-evk monaco-evk-camx monaco-el2 monaco-camx-el2 monaco-staging monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-camx-staging-emmc] = \
    "monaco-evk monaco-evk-camx monaco-staging monaco-el2 monaco-camx-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype0] = "monaco-ac-evk monaco-evk-camera-imx577 monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype0-emmc] = "monaco-ac-evk monaco-evk-camera-imx577 monaco-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype1] = "monaco-ac-evk monaco-evk-ifp-mezzanine monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype1-emmc] = "monaco-ac-evk monaco-evk-ifp-mezzanine monaco-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype3] = "monaco-evk monaco-evk-ifp-mezzanine monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype3-emmc] = "monaco-evk monaco-evk-ifp-mezzanine monaco-el2 monaco-evk-emmc"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype3-staging] = \
    "monaco-evk monaco-evk-ifp-mezzanine monaco-staging monaco-evk-staging monaco-el2 monaco-evk-sd-card"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype3-staging-emmc] = \
    "monaco-evk monaco-evk-ifp-mezzanine monaco-staging monaco-evk-staging monaco-el2 monaco-evk-emmc"

FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-el2gh] = "qcs8300-ride"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-el2gh-staging] = "qcs8300-ride monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp] = "qcs8300-ride monaco-el2"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-staging] = \
    "qcs8300-ride monaco-el2 monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-el2gh-camx] = "qcs8300-ride qcs8300-ride-camx"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-el2gh-camx-staging] = \
    "qcs8300-ride qcs8300-ride-camx monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-camx] = \
    "qcs8300-ride qcs8300-ride-camx monaco-el2 monaco-camx-el2"
FIT_DTB_COMPATIBLE[qcom_qcs8300-adp-camx-staging] = \
    "qcs8300-ride qcs8300-ride-camx monaco-el2 monaco-camx-el2 monaco-staging"

FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5] = \
    "monaco-draco-evk monaco-el2"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-el2gh] = \
    "monaco-draco-evk"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-el2gh-staging] = \
    "monaco-draco-evk monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-staging] = \
    "monaco-draco-evk monaco-el2 monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-camx] = \
    "monaco-draco-evk monaco-el2 monaco-draco-evk-camx monaco-camx-el2"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-el2gh-camx] = \
    "monaco-draco-evk monaco-draco-evk-camx"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-el2gh-camx-staging] = \
    "monaco-draco-evk monaco-draco-evk-camx monaco-staging"
FIT_DTB_COMPATIBLE[qcom_qcs8275-iot-subtype5-camx-staging] = \
    "monaco-draco-evk monaco-el2 monaco-draco-evk-camx monaco-camx-el2 monaco-staging"

# ---------- talos ----------
FIT_DTB_COMPATIBLE[qcom_qcs615-adp-el2gh] = "qcs615-ride"
FIT_DTB_COMPATIBLE[qcom_qcs615-adp-el2gh-staging] = \
    "qcs615-ride talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-adp] = \
    "qcs615-ride talos-el2"
FIT_DTB_COMPATIBLE[qcom_qcs615-adp-staging] = \
    "qcs615-ride talos-el2 talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-el2gh] = \
    "talos-evk talos-evk-camera-imx577"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-el2gh-staging] = \
    "talos-evk talos-evk-camera-imx577 talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot] = \
    "talos-evk talos-evk-camera-imx577 talos-el2"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-staging] = \
    "talos-evk talos-evk-camera-imx577 talos-el2 talos-staging talos-evk-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-el2gh-camx] = "talos-evk talos-evk-camx"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-camx-staging] = \
    "talos-evk talos-evk-camx talos-el2 talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-camx] = \
    "talos-evk talos-evk-camx talos-el2"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-el2gh-camx-staging] = \
    "talos-evk talos-evk-camx talos-staging"
# Compatible string "qcom,talos-evk-lvds-auo,g133han01-staging" encodes as
# "qcom_talos-evk-lvds-auo_g133han01-staging" (both commas become underscores).
FIT_DTB_COMPATIBLE[qcom_talos-evk-lvds-auo_g133han01-el2gh] = \
    "talos-evk talos-evk-lvds-auo_g133han01"
FIT_DTB_COMPATIBLE[qcom_talos-evk-lvds-auo_g133han01-el2gh-staging] = \
    "talos-evk talos-evk-lvds-auo_g133han01 talos-staging"
FIT_DTB_COMPATIBLE[qcom_talos-evk-lvds-auo_g133han01] = \
    "talos-evk talos-evk-lvds-auo_g133han01 talos-el2"
FIT_DTB_COMPATIBLE[qcom_talos-evk-lvds-auo_g133han01-staging] = \
    "talos-evk talos-evk-lvds-auo_g133han01 talos-el2 talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8] = \
    "talos-lyra-evk talos-el2"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-el2gh] = \
    "talos-lyra-evk"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-el2gh-staging] = \
    "talos-lyra-evk talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-staging] = \
    "talos-lyra-evk talos-el2 talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-camx] = \
    "talos-lyra-evk talos-lyra-evk-camx talos-el2"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-el2gh-camx] = \
    "talos-lyra-evk talos-lyra-evk-camx"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-el2gh-camx-staging] = \
    "talos-lyra-evk talos-lyra-evk-camx talos-staging"
FIT_DTB_COMPATIBLE[qcom_qcs615-iot-subtype8-camx-staging] = \
    "talos-lyra-evk talos-lyra-evk-camx talos-el2 talos-staging"

# ---------- kodiak ----------
FIT_DTB_COMPATIBLE[qcom_qcm6490-idp-staging] = "qcm6490-idp kodiak-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcm6490-idp-el2gh-staging] = "qcm6490-idp kodiak-staging"
FIT_DTB_COMPATIBLE[qcom_qcm6490-idp] = "qcm6490-idp kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcm6490-idp-el2gh] = "qcm6490-idp"

FIT_DTB_COMPATIBLE[qcom_qcs5430-iot] = \
    "qcs6490-rb3gen2 kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-el2gh] = \
    "qcs6490-rb3gen2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot] = \
    "qcs6490-rb3gen2 kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-el2gh] = \
    "qcs6490-rb3gen2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-staging] = \
    "qcs6490-rb3gen2 kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-el2gh-staging] = \
    "qcs6490-rb3gen2 kodiak-staging qcs6490-rb3gen2-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-staging] = \
    "qcs6490-rb3gen2 kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-el2gh-staging] = \
    "qcs6490-rb3gen2 kodiak-staging qcs6490-rb3gen2-staging"

FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype9] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype9-el2gh] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype9] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype9-el2gh] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype9-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-staging qcs6490-rb3gen2-industrial-mezzanine-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype9-el2gh-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-staging qcs6490-rb3gen2-industrial-mezzanine-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype9-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-staging qcs6490-rb3gen2-industrial-mezzanine-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype9-el2gh-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine kodiak-staging qcs6490-rb3gen2-industrial-mezzanine-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype13] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine qcs6490-rb3gen2-industrial-mezzanine-bt-uart kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype13-el2gh] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-industrial-mezzanine qcs6490-rb3gen2-industrial-mezzanine-bt-uart"

FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-el2gh] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-el2gh] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-el2gh-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-staging qcs6490-rb3gen2-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-el2gh-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine kodiak-staging qcs6490-rb3gen2-staging"

FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-el2gh-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-el2gh-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-el2gh-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-el2gh-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-camx] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-el2gh-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs5430-iot-subtype2-el2gh-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-el2gh-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging kodiak-el2"
FIT_DTB_COMPATIBLE[qcom_qcs6490-iot-subtype2-el2gh-camx-staging] = \
    "qcs6490-rb3gen2 qcs6490-rb3gen2-vision-mezzanine-camx kodiak-staging qcs6490-rb3gen2-staging"
# ---------- glymur ----------
FIT_DTB_COMPATIBLE[qcom_glymur-crd-staging] = "glymur-crd glymur-staging"
FIT_DTB_COMPATIBLE[qcom_glymur-crd-camx] = "glymur-crd glymur-crd-camx"

# ---------- shikra ----------
FIT_DTB_COMPATIBLE[qcom_shikracqm-itp] = "shikra-cqm-evk shikra-cqm-evk-imx577-camera shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp] = "shikra-cqs-evk shikra-cqm-evk-imx577-camera shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp] = "shikra-iqs-evk shikra-iqs-evk-imx577-camera shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqm-itp-hdmi] = "shikra-cqm-evk shikra-cqm-cqs-evk-hdmi shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-hdmi] = "shikra-cqs-evk shikra-cqm-cqs-evk-hdmi shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-dlc] = "shikra-iqs-evk shikra-iqs-evk-dlc-panel shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-lvds-auo-g133han01] = "shikra-iqs-evk shikra-iqs-evk-lvds-auo_g133han01 shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-camx] = "shikra-cqs-evk shikra-cqs-evk-camx shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-camx] = "shikra-iqs-evk shikra-iqs-evk-camx shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqm-itp-camx] = "shikra-cqm-evk shikra-cqm-evk-camx shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-r10.0-subtype0] = \
    "shikra-iqs-evk shikra-iqs-evk-imx577-camera shikra-iqs-evk-m2-wifi-bt shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-r8.0-subtype1] = \
    "shikra-iqs-evk shikra-iqs-evk-imx577-camera shikra-iqs-evk-m2-wifi-bt shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqm-itp-hdmi-el2gh] = \
    "shikra-cqm-evk shikra-cqm-cqs-evk-hdmi"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-hdmi-el2gh] = \
    "shikra-cqs-evk shikra-cqm-cqs-evk-hdmi"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-dlc-el2gh] = \
    "shikra-iqs-evk shikra-iqs-evk-dlc-panel"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-lvds-auo-g133han01-el2gh] = \
    "shikra-iqs-evk shikra-iqs-evk-lvds-auo_g133han01"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-el2gh-camx] = \
    "shikra-cqs-evk shikra-cqs-evk-camx"
FIT_DTB_COMPATIBLE[qcom_shikraiqs-itp-el2gh-camx] = \
    "shikra-iqs-evk shikra-iqs-evk-camx"
FIT_DTB_COMPATIBLE[qcom_shikracqm-itp-el2gh-camx] = \
    "shikra-cqm-evk shikra-cqm-evk-camx"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-staging] = \
    "shikra-cqs-evk shikra-cqm-evk-imx577-camera shikra-cqs-evk-staging shikra-el2"
FIT_DTB_COMPATIBLE[qcom_shikracqs-itp-el2gh-staging] = \
    "shikra-cqs-evk shikra-cqm-evk-imx577-camera shikra-cqs-evk-staging"

# ---------- nord ----------
FIT_DTB_COMPATIBLE[qcom_qam8x97p-qam] = "nord-ride-embedded"
FIT_DTB_COMPATIBLE[qcom_nord-qam] = "nord-rrd"
FIT_DTB_COMPATIBLE[qcom_qam8x97p-qam-camx] = "nord-ride-embedded nord-ride-embedded-camx"
FIT_DTB_COMPATIBLE[qcom_nord-qam-camx] = "nord-rrd nord-rrd-camx"
FIT_DTB_COMPATIBLE[qcom_iq10800md-qam] = "nord-rrd"
FIT_DTB_COMPATIBLE[qcom_iq10800md-qam-camx] = "nord-rrd nord-rrd-camx"
FIT_DTB_COMPATIBLE[qcom_qam8x97p-qam-subtype6] = "nord-rrd"
FIT_DTB_COMPATIBLE[qcom_qam8x97p-qam-subtype6-camx] = "nord-rrd nord-rrd-camx"
