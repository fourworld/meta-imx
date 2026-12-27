SUMMARY = "Learn systemd configuration (watchdog, NTP)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
	file://10-learn-watchdog.conf;subdir=${BP} \
	file://10-learn-ntp.conf;subdir=${BP} \
"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${sysconfdir}/systemd/system.conf.d
	install -m 0644 ${S}/10-learn-watchdog.conf \
		${D}${sysconfdir}/systemd/system.conf.d/
	install -d ${D}${sysconfdir}/systemd/timesyncd.conf.d
	install -m 0644 ${S}/10-learn-ntp.conf \
		${D}${sysconfdir}/systemd/timesyncd.conf.d/
}

FILES:${PN} += " \
	${sysconfdir}/systemd/system.conf.d/10-learn-watchdog.conf \
	${sysconfdir}/systemd/timesyncd.conf.d/10-learn-ntp.conf \
"

RDEPENDS:${PN} += "systemd udev"
