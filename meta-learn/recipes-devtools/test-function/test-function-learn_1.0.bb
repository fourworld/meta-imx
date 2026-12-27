SUMMARY = "UART and Watchdog test applications for learn boards"
DESCRIPTION = "Simple UART and watchdog test programs for RS232/RS485 and watchdog testing"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI = " \
	file://uart_test.c;subdir=${BP} \
	file://watchdog.c;subdir=${BP} \
	file://Makefile;subdir=${BP} \
"

PACKAGE_ARCH = "${MACHINE_ARCH}"

S = "${UNPACKDIR}/${BP}"

do_compile() {
	oe_runmake
}

do_install() {
	install -d ${D}${bindir}
	install -m 0755 ${S}/uart_test ${D}${bindir}/uart_test
	install -m 0755 ${S}/watchdog_test ${D}${bindir}/watchdog_test
}

FILES:${PN} += " \
	${bindir}/uart_test \
	${bindir}/watchdog_test \
"