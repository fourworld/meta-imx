# meta-learn

本层是学习用增量层，基于官方 meta-imx / meta-freescale 的 -learn 分支。

规则：
- 官方 meta-imx / meta-freescale 原文件只读；
- 本层只放新增 recipe、bbappend、配置和 patch；
- 不要把 meta-myir 加入 BBLAYERS，不要修改官方层文件；
- 镜像为 core-image-learn / core-image-burn-learn；
- 构建入口为 tools/imx-setup-release-learn.sh。