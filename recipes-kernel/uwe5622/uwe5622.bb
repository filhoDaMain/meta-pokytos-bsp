SUMMARY = "Linux kernel drivers for the Unisoc/Spreadtrum uwe5622 wireless connectivity chipset"
DESCRIPTION = "${SUMMARY}"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6"
COMPATIBLE_MACHINE = "sun50i"

inherit module

BRANCH = "master"
SRCREV = "42f2b31c8e10364213c3b284f87e8ae0fe70dd39"

SRC_URI = "\
    git://github.com/armbian/uwe5622.git;protocol=https;branch=${BRANCH} \
"

# Fix Yocto build
SRC_URI += "\
    file://0001-Makefile-Fix-for-Yocto-builds.patch \
"

S = "${WORKDIR}/git"
EXTRA_OEMAKE:append = " S=${S}"


# Kernel configs to compile uwe5622 drivers
EXTRA_OEMAKE:append = " \
    CONFIG_AW_WIFI_DEVICE_UWE5622=y \
    CONFIG_AW_BIND_VERIFY=y \
    CONFIG_TTY_OVERY_SDIO=m \
    CONFIG_AW_WIFI_DEVICE_UWE5622=y \
    CONFIG_WLAN_UWE5622=m \
    CONFIG_SPRDWL_NG=m \
    CONFIG_SPARD_WLAN_SUPPORT=y \
    CONFIG_SUNXI_ADDR_MGT=y \
    CONFIG_UNISOC_WIFI_PS=y \
"

RPROVIDES:${PN} += "\
    kernel-module-sprdbt-tty \
    kernel-module-uwe5622-bsp-sdio \
    kernel-module-sprdwl_ng.ko \
"
