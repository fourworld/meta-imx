SUMMARY = "Learn systemd and udev configuration (watchdog, NTP, touchscreen)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

# 默认不带屏幕触摸
LEARN_TOUCHSCREEN ?= "0"

SRC_URI = " \
	file://10-learn-watchdog.conf;subdir=${BP} \
	file://10-learn-ntp.conf;subdir=${BP} \
	${@bb.utils.contains('LEARN_TOUCHSCREEN', '1', 'file://99-learn-touchscreen.rules;subdir=${BP}', '', d)} \
"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${sysconfdir}/systemd/system.conf.d
	install -m 0644 ${S}/10-learn-watchdog.conf \
		${D}${sysconfdir}/systemd/system.conf.d/
	install -d ${D}${sysconfdir}/systemd/timesyncd.conf.d
	install -m 0644 ${S}/10-learn-ntp.conf \
		${D}${sysconfdir}/systemd/timesyncd.conf.d/
	if [ "${LEARN_TOUCHSCREEN}" = "1" ]; then
		install -d ${D}${sysconfdir}/udev/rules.d
		install -m 0644 ${S}/99-learn-touchscreen.rules \
			${D}${sysconfdir}/udev/rules.d/
	fi
}

FILES:${PN} += " \
	${sysconfdir}/systemd/system.conf.d/10-learn-watchdog.conf \
	${sysconfdir}/systemd/timesyncd.conf.d/10-learn-ntp.conf \
	${@bb.utils.contains('LEARN_TOUCHSCREEN', '1', '${sysconfdir}/udev/rules.d/99-learn-touchscreen.rules', '', d)} \
"

RDEPENDS:${PN} += "systemd udev"
