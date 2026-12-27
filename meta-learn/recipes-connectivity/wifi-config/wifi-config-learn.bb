SUMMARY = "Learn WiFi template configuration"
DESCRIPTION = "Installs wpa_supplicant template, systemd-networkd wlan0 unit and regulatory helper"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit systemd

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
	file://25-wlan0.network;subdir=${BP} \
	file://wpa_supplicant-wlan0.conf;subdir=${BP} \
	file://learn-wifi-regdom.service;subdir=${BP} \
"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${sysconfdir}/systemd/network
	install -m 0644 ${S}/25-wlan0.network \
		${D}${sysconfdir}/systemd/network/

	install -d ${D}${sysconfdir}/wpa_supplicant
	install -m 0600 ${S}/wpa_supplicant-wlan0.conf \
		${D}${sysconfdir}/wpa_supplicant/

	install -d ${D}${systemd_system_unitdir}
	install -m 0644 ${S}/learn-wifi-regdom.service \
		${D}${systemd_system_unitdir}/

	install -d ${D}${sysconfdir}/systemd/system/multi-user.target.wants
	ln -sf ${systemd_system_unitdir}/wpa_supplicant@wlan0.service \
		${D}${sysconfdir}/systemd/system/multi-user.target.wants/wpa_supplicant@wlan0.service
}

FILES:${PN} += " \
	${sysconfdir}/systemd/network/25-wlan0.network \
	${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf \
	${systemd_system_unitdir}/learn-wifi-regdom.service \
	${sysconfdir}/systemd/system/multi-user.target.wants/wpa_supplicant@wlan0.service \
"

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "learn-wifi-regdom.service"
SYSTEMD_AUTO_ENABLE = "enable"

RDEPENDS:${PN} += "wpa-supplicant iw wireless-regdb-static"
