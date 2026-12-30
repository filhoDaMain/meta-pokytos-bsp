SUMMARY = "OrangePI Zero3 Bluetooth and Wi-Fi packages"
SECTION = "kernel"
COMPATIBLE_MACHINE = "opizero3"
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup


# Bundle
PROVIDES = "${PACKAGES}"
PACKAGES += "\
    packagegroup-opizero3-connectivity-wifi \
"

# Sub packages
SUMMARY:packagegroup-opizero3-connectivity-wifi = "Drivers and firmware for opizero3 Wi-Fi support"
RDEPENDS:packagegroup-opizero3-connectivity-wifi = "\
    kernel-module-sunxi-addr \
    kernel-module-uwe5622-bsp-sdio \
    kernel-module-sprdwl-ng \
    uwe5622-firmware \
"
