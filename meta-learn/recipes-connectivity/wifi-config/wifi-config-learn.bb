SUMMARY = "Learn WiFi template configuration"
DESCRIPTION = "Installs wpa_supplicant template, systemd-networkd wlan0 unit and regulatory helper"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Site-specific defaults; override in local.conf if needed.
LEARN_WIFI_SSID ?= "name"
LEARN_WIFI_PSK ?= "password"
LEARN_WIFI_COUNTRY ?= "CN"
LEARN_WIFI_HIDDEN ?= "0"
LEARN_WIFI_KEY_MGMT ?= ""
LEARN_WIFI_IEEE80211W ?= "0"
LEARN_WIFI_SAE_PWE ?= ""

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
	WPA_CONF=${D}${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf
	sed -e 's|@LEARN_WIFI_SSID@|${LEARN_WIFI_SSID}|g' \
		-e 's|@LEARN_WIFI_PSK@|${LEARN_WIFI_PSK}|g' \
		${S}/wpa_supplicant-wlan0.conf > ${WPA_CONF}
	case "${LEARN_WIFI_HIDDEN}" in
		1|yes|true|on|YES|TRUE|ON)
			sed -i '/^}/i\    scan_ssid=1' ${WPA_CONF}
			;;
	esac
	if [ -n "${LEARN_WIFI_KEY_MGMT}" ]; then
		sed -i "/^}/i\\    key_mgmt=${LEARN_WIFI_KEY_MGMT}" ${WPA_CONF}
	fi
	if [ -n "${LEARN_WIFI_IEEE80211W}" ] && [ "${LEARN_WIFI_IEEE80211W}" != "0" ]; then
		sed -i "/^}/i\\    ieee80211w=${LEARN_WIFI_IEEE80211W}" ${WPA_CONF}
	fi
	if [ -n "${LEARN_WIFI_SAE_PWE}" ]; then
		sed -i "/^}/i\\    sae_pwe=${LEARN_WIFI_SAE_PWE}" ${WPA_CONF}
	fi
	chmod 0600 ${WPA_CONF}

	install -d ${D}${systemd_system_unitdir}
	sed -e 's|@LEARN_WIFI_COUNTRY@|${LEARN_WIFI_COUNTRY}|g' \
		${S}/learn-wifi-regdom.service \
		> ${D}${systemd_system_unitdir}/learn-wifi-regdom.service
	chmod 0644 ${D}${systemd_system_unitdir}/learn-wifi-regdom.service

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
