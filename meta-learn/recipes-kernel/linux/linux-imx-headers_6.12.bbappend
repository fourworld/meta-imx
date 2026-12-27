# 开发阶段：linux-imx-headers 也使用本地 hub/linux-imx，
# 避免从 GitHub 全量 clone 内核仓库。
LINUX_IMX_SRC = "git://${HOME}/project/hub/linux-imx;protocol=file;branch=${SRCBRANCH}"

SRCBRANCH = "lf-6.12.y-learn"

# 稳定后不要启用 AUTOREV，可复现构建必须固定 SRCREV
SRCREV = "${AUTOREV}"

# 官方 headers recipe 的基线提交，已存在于本地 lf-6.12.y-learn 分支历史中
# SRCREV = "df24f9428e38740256a410b983003a478e72a7c0"
