DESCRIPTION = "Learn console-only terminal image"
LICENSE = "MIT"

inherit core-image

# 按之前约定，主镜像保留 dpkg/apt；如果只做最小控制台镜像，可以删除这一行。
IMAGE_FEATURES += "package-management"

# 可选：需要 SSH 登录时再放开
# IMAGE_FEATURES += "ssh-server-openssh"

# 可选：上电后不登录、自动进入 root shell
# 需要配合 local.conf 的 empty-root-password 使用
# IMAGE_FEATURES += "serial-autologin-root"

IMAGE_INSTALL += " \
    u-boot-imx-env \
    libubootenv \
    libubootenv-bin \
    uboot-env \
    systemd-config \
"

export IMAGE_BASENAME = "core-image-terminal-learn"
