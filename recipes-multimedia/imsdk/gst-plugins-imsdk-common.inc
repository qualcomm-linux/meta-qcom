# Common configuration for IMSDK GStreamer plugins recipes
# This file contains shared settings used by base, OSS, and proprietary recipes

SECTION = "multimedia"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=2998c54c288b081076c9af987bdf4838"

inherit cmake features_check pkgconfig gobject-introspection

REQUIRED_DISTRO_FEATURES = "opengl"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
    git://github.com/qualcomm/qimsdk;protocol=https;nobranch=1;tag=${PV} \
    file://0001-cmake-link-OpenCV-by-full-library-path.patch \
"

SRCREV = "b5a61a107414ac669e0bda62c82c7abb7363bfd1"

DEPENDS += "\
    gstreamer1.0 \
    gstreamer1.0-plugins-base \
"

# This package is currently only used and tested on ARMv8 (aarch64) machines.
# Therefore, builds for other architectures are not necessary and are explicitly excluded.
COMPATIBLE_MACHINE = "^$"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

PACKAGECONFIG[base]             = "-DENABLE_GST_PLUGIN_BASE=ON, -DENABLE_GST_PLUGIN_BASE=OFF, json-glib virtual/egl virtual/libgbm virtual/libgles2 virtual/libgles3"
PACKAGECONFIG[builder-cpp]      = "-DENABLE_APP_BUILDER_CPP=1, -DENABLE_APP_BUILDER_CPP=0, yaml-cpp"
PACKAGECONFIG[builder-cpp-apps] = "-DENABLE_APP_BUILDER_CPP_EXAMPLES=1, -DENABLE_APP_BUILDER_CPP_EXAMPLES=0, cairo"
PACKAGECONFIG[camera]           = "-DENABLE_GST_PLUGIN_CAMERA_BASE=ON -DENABLE_GST_PLUGIN_QMMFSRC=1 -DENABLE_GST_PLUGIN_JPEGENC=1, \
                                   -DENABLE_GST_PLUGIN_CAMERA_BASE=OFF -DENABLE_GST_PLUGIN_QMMFSRC=0 -DENABLE_GST_PLUGIN_JPEGENC=0, camera-service userspace-resource-manager"
PACKAGECONFIG[camera-apps]      = "-DENABLE_GST_SAMPLE_APPS_CAMERA=1, -DENABLE_GST_SAMPLE_APPS_CAMERA=0, camera-service qcom-fastcv-binaries"
PACKAGECONFIG[messaging]        = "-DENABLE_GST_MESSAGING_PLUGINS=1, -DENABLE_GST_MESSAGING_PLUGINS=0, librdkafka mosquitto"
PACKAGECONFIG[ml]               = "-DENABLE_GST_ML_PLUGINS=1, -DENABLE_GST_ML_PLUGINS=0, cairo fontconfig json-glib libeigen opencv4, liberation-fonts"
PACKAGECONFIG[onnx]             = "-DENABLE_GST_PLUGIN_MLONNX=1, -DENABLE_GST_PLUGIN_MLONNX=0, onnx onnxruntime"
PACKAGECONFIG[python]           = "-DENABLE_GST_PYTHON=ON -DENABLE_APP_BUILDER_PYTHON=1 -DPYTHON_SITEPACKAGES_DIR=${PYTHON_SITEPACKAGES_DIR}, \
                                   -DENABLE_GST_PYTHON=OFF -DENABLE_APP_BUILDER_PYTHON=0, , gstreamer1.0-python python3-pyyaml gst-plugins-imsdk-base"
PACKAGECONFIG[python-apps]      = "-DENABLE_GST_PYTHON_EXAMPLES=1, -DENABLE_GST_PYTHON_EXAMPLES=0"
PACKAGECONFIG[qairt]            = "-DENABLE_GST_QAIRT_PLUGINS=1 -DENABLE_GST_PLUGIN_MLTOOLS=1, -DENABLE_GST_QAIRT_PLUGINS=0 -DENABLE_GST_PLUGIN_MLTOOLS=0, fastrpc qairt-sdk, qairt-sdk"
PACKAGECONFIG[redissink]        = "-DENABLE_GST_PLUGIN_REDISSINK=1, -DENABLE_GST_PLUGIN_REDISSINK=0, hiredis"
PACKAGECONFIG[sample-apps]      = "-DENABLE_GST_SAMPLE_APPS=1, -DENABLE_GST_SAMPLE_APPS=0, opencv4 cairo json-glib libsoup gstreamer1.0-plugins-bad pipewire"
PACKAGECONFIG[smartvencbin]     = "-DENABLE_GST_PLUGIN_SMARTVENCBIN=1, -DENABLE_GST_PLUGIN_SMARTVENCBIN=0, smart-venc-ctrl-algo"
PACKAGECONFIG[sw]               = "-DENABLE_GST_SOFTWARE_PLUGINS=1, -DENABLE_GST_SOFTWARE_PLUGINS=0, gstreamer1.0-rtsp-server"
PACKAGECONFIG[tflite]           = "-DENABLE_GST_PLUGIN_MLTFLITE=1, -DENABLE_GST_PLUGIN_MLTFLITE=0, tensorflow-lite"
PACKAGECONFIG[tools]            = "-DENABLE_GST_PLUGIN_TOOLS=1, -DENABLE_GST_PLUGIN_TOOLS=0, gstreamer1.0-rtsp-server"
PACKAGECONFIG[videoproc]        = "-DENABLE_GST_VIDEOPROC_PLUGINS=1, -DENABLE_GST_VIDEOPROC_PLUGINS=0, cairo fontconfig, liberation-fonts"

# The TFLite plugin loads the TensorFlow Lite library at runtime using dlopen(). To ensure runtime availability, added runtime dependency on 'tensorflow-lite'.
RDEPENDS:${PN}-qtimltflite += "tensorflow-lite"

# The Smart Video Encoder plugin loads the libVideoCtrl library at runtime using dlopen(). To ensure runtime availability, added runtime dependency on 'smart-venc-ctrl-algo'.
RDEPENDS:${PN}-qtismartvencbin += "smart-venc-ctrl-algo"

# The MQTT adaptor loads the mosquitto library at runtime using dlopen(). MQTT server also needed to exercise the use-case.
# To ensure runtime availability, added runtime dependency on 'mosquitto'.
RDEPENDS:libgstqtimqttadaptor += "mosquitto"

# qtivoverlay and qtimlpostprocess render text using a fontconfig-resolved font.
# liberation-fonts is a pure runtime font resource; it is not linked at build time.
RDEPENDS:${PN}-qtivoverlay += "liberation-fonts"
RDEPENDS:${PN}-qtimlpostprocess += "liberation-fonts"

RDEPENDS:${PN}-apps += "${@bb.utils.contains('PACKAGECONFIG', 'python', 'python3-opencv python3-pycairo', '', d)} \
                        ${@bb.utils.contains('PACKAGECONFIG', 'python-apps', 'python3-core gstreamer1.0-python python3-pygobject gtk+3 python3-opencv', '', d)} \
                        ${@bb.utils.contains('PACKAGECONFIG', 'webrtc', 'gstreamer1.0-plugins-bad-webrtc', '', d)}"
