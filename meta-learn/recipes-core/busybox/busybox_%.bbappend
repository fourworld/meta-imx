FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://simple-learn.script;subdir=${BP}"

do_install:append() {
	install -d ${D}${sysconfdir}/udhcpc.d
	install -m 0755 ${UNPACKDIR}/${BP}/simple-learn.script \
		${D}${sysconfdir}/udhcpc.d/50default
	sed -i "s:/SBIN_DIR/:${base_sbindir}/:" \
		${D}${sysconfdir}/udhcpc.d/50default
}
