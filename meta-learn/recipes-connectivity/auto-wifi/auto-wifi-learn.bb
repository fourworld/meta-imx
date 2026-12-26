SUMMARY = "Auto wifi ap and sta"
DESCRIPTION = "Script to connect wifi sta and ap for learn boards"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${THISDIR}/files/COPYING;md5=1c3a7fb45253c11c74434676d84fe7dd"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
	file://ifup_wifi_ap;subdir=${BP} \
	file://ifup_wifi_sta;subdir=${BP} \
	file://learn_hostapd.conf;subdir=${BP} \
	file://learn_udhcpd.conf;subdir=${BP} \
	file://COPYING;subdir=${BP} \
"

PACKAGE_ARCH = "${MACHINE_ARCH}"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${bindir}
	install -d ${D}${sysconfdir}

	install -m 0755 ${S}/ifup_wifi_ap ${D}${bindir}/
	install -m 0755 ${S}/ifup_wifi_sta ${D}${bindir}/
	install -m 0644 ${S}/learn_hostapd.conf ${D}${sysconfdir}/
	install -m 0644 ${S}/learn_udhcpd.conf ${D}${sysconfdir}/
}

FILES:${PN} += " \
	${bindir}/ifup_wifi_ap \
	${bindir}/ifup_wifi_sta \
	${sysconfdir}/learn_hostapd.conf \
	${sysconfdir}/learn_udhcpd.conf \
"
