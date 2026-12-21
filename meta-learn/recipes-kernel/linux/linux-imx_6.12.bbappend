# 开发阶段：使用本地 hub/linux-imx 的 lf-6.12.y-learn 分支
LINUX_IMX_SRC = "git://${HOME}/project/hub/linux-imx;protocol=file;branch=${SRCBRANCH}"
# LINUX_IMX_SRC = "git://github.com/fourworld/linux-imx.git;protocol=https;branch=${SRCBRANCH}"

SRCBRANCH = "lf-6.12.y-learn"

# 稳定后不要启用 AUTOREV，可复现构建必须固定 SRCREV
SRCREV = "${AUTOREV}"
# 下面引号里必须填 4.1.3 第四步中 cd ~/project/hub/linux-imx && git rev-parse HEAD 的输出
# SRCREV = "<粘贴 kernel fork 的 40 位提交号>"

IMX_KERNEL_CONFIG_AARCH64 = "${KERNEL_DEVICETREE_BASENAME}_defconfig"
