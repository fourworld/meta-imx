FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

# UBOOT_SRC = "git://github.com/fourworld/uboot-imx.git;protocol=https"
# 开发阶段：使用本地 hub/uboot-imx 的 lf_v2025.04-learn 分支
UBOOT_SRC = "git://${HOME}/project/hub/uboot-imx;protocol=file"
SRCBRANCH = "lf_v2025.04-learn"
# 填 4.2.3.7 中 cd ~/project/hub/uboot-imx && git rev-parse HEAD 的输出
# SRCREV = "<粘贴 U-Boot fork 的 40 位提交号>"
SRCREV = "${AUTOREV}"

SRC_URI:append = "${@bb.utils.contains('DISTRO_FEATURES', 'secure-boot', ' file://ahab.cfg', '', d)}"
