# Copyright 2018-2021 NXP
# Released under the MIT license (see COPYING.MIT for the terms)
#
# 本文件参考 NXP imx-image-core.bb 的配置项整理为 learn 纯控制台终端镜像：
# 通过注释/取消注释选择需要的 IMAGE_FEATURES / IMAGE_INSTALL 项。

DESCRIPTION = "Learn console-only terminal image"

inherit core-image

# ===== 可选：性能分析工具组（当前注释，不启用） =====
# tools-profile -> packagegroup-core-tools-profile
# 安装 perf、powertop、lttng-tools、babeltrace、systemtap、valgrind、
# blktrace、systemd-analyze 等性能分析和跟踪工具。
# IMAGE_FEATURES += " \
#     tools-profile \
# "

# ===== 可选：目标机开发工具组（当前注释，不启用） =====
# tools-sdk -> packagegroup-core-sdk、
#              packagegroup-core-standalone-sdk-target
# 在目标 rootfs 中安装 gcc、make、头文件、开发库等，便于板上编译。
# IMAGE_FEATURES += " \
#     tools-sdk \
# "

# ===== 包管理工具（当前启用） =====
# package-management -> 在 package_deb 下安装 dpkg、apt 并保留包管理数据库，
# 可在板子上使用 dpkg/apt 查询或安装软件包。
# 如果只做最小控制台镜像，可以注释掉。
IMAGE_FEATURES += " \
    package-management \
"

# ===== 可选：启动画面（当前注释，不启用） =====
# splash -> ${SPLASH}（当前 MACHINE_FEATURES 含 screen 时为 psplash）
# 启动时显示 framebuffer logo/启动画面；它不是 Weston 桌面，
# 但纯控制台镜像通常可以不启用。
# IMAGE_FEATURES += " \
#     splash \
# "

# ===== 可选：NFS 客户端（当前注释，不启用） =====
# nfs-client -> packagegroup-core-nfs-client
# 安装 NFS 客户端工具，用于挂载 NFS 根文件系统或共享目录。
# IMAGE_FEATURES += " \
#     nfs-client \
# "

# ===== 可选：调试工具组（当前注释，不启用） =====
# tools-debug -> packagegroup-core-tools-debug
# 安装 gdb、gdbserver、strace、libc-mtrace 等调试工具。
# IMAGE_FEATURES += " \
#     tools-debug \
# "

# ===== SSH 远程登录服务（当前启用） =====
# ssh-server-openssh -> packagegroup-core-ssh-openssh
# 安装 OpenSSH server（sshd）等，允许通过网络 SSH 登录终端。
# 只使用本地串口控制台时可注释掉。
IMAGE_FEATURES += " \
    ssh-server-openssh \
"

# ===== 硬件编解码（当前启用） =====
# hwcodecs -> ${MACHINE_HWCODECS}
# 安装 machine 配置指定的 NXP 硬件编解码/多媒体软件包，不是图形桌面。
IMAGE_FEATURES += " \
    hwcodecs \
"

# ===== 登录与调试权限（当前启用） =====
# allow-empty-password：允许用户使用空密码；
# allow-root-login：允许 root 用户登录；
# empty-root-password：把 root 密码置空。
# 这些选项方便学习和调试，生产镜像应关闭或设置密码。
IMAGE_FEATURES += " \
    allow-empty-password \
    allow-root-login \
    empty-root-password \
"

# ===== rootfs postinst 日志（当前启用） =====
# post-install-logging：记录 rootfs 安装后脚本的执行日志，
# 便于排查服务或软件包安装问题。
IMAGE_FEATURES += " \
    post-install-logging \
"

# ===== Wayland / Weston 图形会话（已注释，terminal 镜像不启用） =====
# 当 DISTRO_FEATURES 含 wayland 时加入 weston image feature，
# 它映射到 packagegroup-core-weston（weston、weston-init、weston-examples、
# wayland-utils），启动后进入 Weston 图形会话，不是纯终端镜像。
# 注意：取消注释会重新把 Weston 引入本镜像。
# IMAGE_FEATURES += " \
#     ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'weston','', d)} \
# "

# ===== 串口控制台自动登录 root（当前启用） =====
# serial-autologin-root：配合 empty-root-password，在串口控制台自动登录 root，
# 上电后无需输入用户名/密码直接进入 shell。
# 生产镜像有空口令和免登录安全风险，按需保留或注释掉。
IMAGE_FEATURES += " \
    serial-autologin-root \
"

# ===== 可选：SDK 静态库开发包（当前注释，不启用） =====
# SDKIMAGE_FEATURES 仅影响 bitbake -c populate_sdk 生成的 SDK，
# 不直接影响普通 rootfs；staticdev-pkgs 让 SDK 包含 .a 静态库开发包。
# SDKIMAGE_FEATURES:append = " \
#     staticdev-pkgs \
# "

# ===== 本项目的板级基础包（当前启用） =====
# u-boot-imx-env：U-Boot 初始环境数据包，提供
#   /etc/u-boot-imx-initial-env* 等文件；
# libubootenv：libubootenv 共享库；
# libubootenv-bin：fw_printenv / fw_setenv 命令行工具，用于读写 U-Boot 环境；
# uboot-env：本项目 recipe，安装 /etc/fw_env.config（U-Boot env 位置/偏移）；
# systemd-config：本项目 recipe，安装看门狗和 NTP 的 systemd drop-in 配置；
# wifi-config-learn：本项目 WiFi 模板，安装默认 wpa_supplicant 配置
#   （SSID=name / password=password）、systemd-networkd wlan0 单元，
#   并启用 wpa_supplicant@wlan0 与 regulatory 服务。
IMAGE_INSTALL += " \
    u-boot-imx-env \
    libubootenv \
    libubootenv-bin \
    uboot-env \
    systemd-config \
    wifi-config-learn \
"

# ===== 可选：X11/Wayland 图形和 CRRM 条件包（当前注释，不启用） =====
# weston-xwayland：Weston 的 XWayland 支持模块（依赖 xwayland）；
# xterm：X11 终端模拟器，需要 XWayland/显示服务才能打开窗口；
# imx-secure-enclave-crrm：仅 MACHINE_FEATURES 含 crrm 时安装的
#   Cyber Resilient Recovery Module 安全恢复组件。
# 注意：取消注释 weston-xwayland/xterm 会重新引入图形相关组件。
# IMAGE_INSTALL += " \
#     ${@bb.utils.contains('DISTRO_FEATURES', 'x11 wayland', 'weston-xwayland xterm', '', d)} \
#     ${@bb.utils.contains('MACHINE_FEATURES', 'crrm', 'imx-secure-enclave-crrm', '', d)} \
# "

# ===== 可选：imx-test（当前注释，不启用） =====
# imx-test：NXP i.MX 硬件测试程序集合，用于外设/板级测试。
# IMAGE_INSTALL += " \
#     imx-test \
# "

# ===== 可选：固件服务和 NXP 工具/安全软件包组（当前注释，不启用） =====
# firmwared：NXP 固件服务/守护进程包，用于系统固件加载/管理；
# packagegroup-imx-core-tools：NXP 板级基础工具集合，包含 can-utils、
#   ethtool、i2c-tools、iproute2、iw、libgpiod-tools、minicom、mmc-utils、
#   mtd-utils、ntp、pipewire*、python3-*、rt-tests、udev-extraconf 等；
# packagegroup-imx-security：NXP 安全相关软件包集合，包含 e2fsprogs-mke2fs、
#   keyutils、lvm2、util-linux、openssl-provider-se050、plug-and-trust-ecc、
#   itest、oem-prov-app、smw-tests 等（按 machine 条件展开）。
# IMAGE_INSTALL += " \
#     firmwared \
#     packagegroup-imx-core-tools \
#     packagegroup-imx-security \
# "

# ===== 可选：curl（当前注释，不启用） =====
# curl：HTTP/HTTPS 命令行工具和库，用于网络接口调试。
# IMAGE_INSTALL += " \
#     curl \
# "

# ===== OpenCL 信息工具（当前启用，实际是否安装由 CLINFO 变量决定） =====
# CLINFO 变量默认空字符串；仅 MACHINE_FEATURES 含 imxgpu 时设置为 clinfo，
# 安装 OpenCL 平台/设备信息查看工具 clinfo；
# mx8mm/mx7 显式置空；当前 imx93 解析结果为 CLINFO=""，不会安装 clinfo。
IMAGE_INSTALL += " \
    ${CLINFO} \
"

CLINFO              ?= ""
CLINFO:imxgpu        = "clinfo"
CLINFO:mx8mm-nxp-bsp = ""
CLINFO:mx7-nxp-bsp   = ""

# ===== 可选：Docker 容器运行时（当前注释，不启用） =====
# DOCKER 变量默认空；mx8/mx9 机型定义为 docker，官方 imx-image-core 在
# mx9 上会安装 docker。terminal 镜像默认注释掉，避免引入容器运行时。
# IMAGE_INSTALL += " \
#     ${DOCKER} \
# "

# DOCKER            ?= ""
# DOCKER:mx8-nxp-bsp = "docker"
# DOCKER:mx9-nxp-bsp = "docker"

# 官方 imx-image-core 的 basename（仅说明来源，不启用）
# export IMAGE_BASENAME = "imx-image-core"

# 本镜像部署产物：core-image-terminal-learn-${MACHINE}.rootfs.ext4
export IMAGE_BASENAME = "core-image-terminal-learn"
