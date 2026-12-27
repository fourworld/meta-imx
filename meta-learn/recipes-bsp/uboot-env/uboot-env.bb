SUMMARY = "Learn U-Boot environment configuration"
DESCRIPTION = "Installs /etc/fw_env.config for the learn machine"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = "file://fw_env.config.${MACHINE};subdir=${BP}"

PACKAGE_ARCH = "${MACHINE_ARCH}"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${sysconfdir}
	install -m 0644 ${S}/fw_env.config.${MACHINE} \
		${D}${sysconfdir}/fw_env.config
}

FILES:${PN} += "${sysconfdir}/fw_env.config"
