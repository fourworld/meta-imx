FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

# 上游 swupdate.inc 的 SRC_URI 已有 file://defconfig；
# 本层 priority 10 + FILESEXTRAPATHS，使 file://defconfig 先命中
# meta-learn/recipes-support/swupdate/swupdate/defconfig。
# 不再重复追加 file://defconfig。

SRC_URI += "file://learn-swupdate.cfg"
SRC_URI += "file://learn-swu_public.pem"

DEPENDS:append = " gpgme"

do_install:append() {
	install -d ${D}${sysconfdir}
	install -m 0644 ${UNPACKDIR}/learn-swupdate.cfg ${D}${sysconfdir}/swupdate.cfg
	install -m 0644 ${UNPACKDIR}/learn-swu_public.pem ${D}${sysconfdir}/swu_public.pem
}
