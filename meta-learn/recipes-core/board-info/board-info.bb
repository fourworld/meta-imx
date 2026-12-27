SUMMARY = "Learn board info and SWUpdate launcher"
DESCRIPTION = "Installs hwrevision, sw-versions, board partition info and SWUpdate launcher service"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://licenses/GPL-2;md5=a3ac5472be79591e880a452856ca24d1"

inherit systemd

HW_MAJOR ?= "1"
HW_MINOR ?= "0"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
	file://licenses/GPL-2;subdir=${BP} \
	file://learn-swupdate.service;subdir=${BP} \
	file://learn-swupdate.sh;subdir=${BP} \
	file://board_part_info.conf;subdir=${BP} \
	file://sw-versions;subdir=${BP} \
"

S = "${UNPACKDIR}/${BP}"

do_install() {
	install -d ${D}${systemd_system_unitdir}
	install -d ${D}${sysconfdir}

	install -m 0644 ${S}/learn-swupdate.service \
		${D}${systemd_system_unitdir}/
	install -m 0755 ${S}/learn-swupdate.sh ${D}${sysconfdir}/
	install -m 0644 ${S}/sw-versions ${D}${sysconfdir}/sw-versions
	echo "${MACHINE} ${HW_MAJOR}.${HW_MINOR}" > ${D}${sysconfdir}/hwrevision
	install -m 0644 ${S}/board_part_info.conf \
		${D}${sysconfdir}/board_part_info.conf
}

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "learn-swupdate.service"
SYSTEMD_AUTO_ENABLE = "enable"

RDEPENDS:${PN} += "bash"
