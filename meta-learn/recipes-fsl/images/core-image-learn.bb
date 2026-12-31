require recipes-fsl/images/imx-image-core.bb

# 可选：官方板级测试工具组（MYIR 主镜像启用；会拉入 ltp、gst-examples、
# pipewire、tslib、libgpiod-tools 等较多包）。最小系统先不启用，
# 需要运行 MYIR 同款测试工具时再取消注释。
# IMAGE_FEATURES += " tools-testapps"

# 官方 recipe 用 ${DOCKER} 安装 docker；MYIR 主镜像没有 docker，
# 这里在 mx9 上把 DOCKER 变量清空，使 ${DOCKER} 展开为空。
DOCKER:mx9-nxp-bsp = ""
IMAGE_INSTALL:remove = "imx-test"

# ===== 批次 1：基础环境 / U-Boot env（当前最小系统启用） =====
# auditd：接收内核 audit 记录，避免 kauditd_printk_skb 回退到控制台；
# auditd.conf 的日志上限由 meta-learn 的 audit_%.bbappend 限制。
IMAGE_INSTALL += " \
	u-boot-imx-env \
	libubootenv \
	libubootenv-bin \
	uboot-env \
	systemd-config \
	auditd \
"

# ===== 批次 2：网络调试（按需启用） =====
# IMAGE_INSTALL += "tcpdump iperf3"

# ===== 批次 3：Wi-Fi（当前启用默认模板；驱动见 4.1.5.3） =====
# 板载 WiFi 实际为 RTL8733BU（USB 0bda:b733），已在内核启用 rtl8733bu；
# MACHINE_FEATURES 含 wifi 时基础包已带入 wpa-supplicant、iw、
# wireless-regdb；wifi-config-learn 安装默认模板配置（SSID=name /
# password=password），并启用 wpa_supplicant@wlan0 与 regulatory 服务。
IMAGE_INSTALL += "wifi-config-learn"
# 只有明确需要 AP 模式时才额外安装 hostapd：
# IMAGE_INSTALL += "hostapd"

# ===== 批次 4：Quectel 4G PPP（不采用；无硬件模组，ppp-quectel 已删除） =====
# 如后续提供并验证 Quectel 模组，再按需重新启用 ppp/ppp-quectel。

# ===== 批次 5：音视频/显示/触摸/串口测试（有对应硬件时启用） =====
# IMAGE_INSTALL += "v4l-utils alsa-utils serialcheck libdrm-tests sqlite3"
# IMAGE_INSTALL += "tslib tslib-calibrate tslib-conf tslib-uinput tslib-tests"

# ===== 批次 6：系统工具（按需启用） =====
# IMAGE_INSTALL += "tzdata"

# ===== 批次 7：SWUpdate / A-B OTA（需要 OTA 时启用；board-info 已创建） =====
# IMAGE_INSTALL += "board-info ${SWUPDATE}"

# ===== 批次 8：OP-TEE 示例（仅 OP-TEE 测试时启用；recipe 4.4.0） =====
# IMAGE_INSTALL += "${OPTEE_TEST}"

# ===== 批次 9：开机自启示例（可选；autorun-script 已创建） =====
# IMAGE_INSTALL += "autorun-script"

# ===== 批次 10：可选测试/演示 recipe =====
# lvgl-learn、test-function-learn 已创建；tools-learn 暂不创建。
# 需要对应功能时再按需取消注释：
# IMAGE_INSTALL += "lvgl-learn"
# IMAGE_INSTALL += "test-function-learn"
# IMAGE_INSTALL += "tools-learn"   # 需先按 5.2.7 创建 recipe

# ===== SWUpdate / A-B OTA 包列表（默认不安装） =====
# 变量本身只定义包列表，不会把包加入镜像；
# 需要 OTA 功能时，取消上方“批次 7”的注释：
#     IMAGE_INSTALL += "board-info ${SWUPDATE}"
#
# 启用条件：
#   1) BBLAYERS 已包含 meta-swupdate 和 meta-swupdate-imx；
#      2.4 的 imx-setup-release-learn.sh 会按目录存在自动加入，
#      可用 bitbake-layers show-layers 确认；
#   2) 目标机型的 MACHINEOVERRIDES 包含 mx9-nxp-bsp（imx93 已包含）；
#      其他机型没有该 override，SWUPDATE 保持空字符串；
#   3) board-info 提供 /etc/swupdate.cfg、/etc/swu_public.pem、
#      learn-swupdate.sh、learn-swupdate.service 等 OTA 运行时文件；
#      板上 A/B 分区和 U-Boot 环境需按 5.2.4/4.9 配套设置。
SWUPDATE ?= ""
SWUPDATE:mx9-nxp-bsp = "lua swupdate swupdate-www swupdate-progress swupdate-client swupdate-tools-ipc systemd-swusys json-c"

# ===== OP-TEE 示例包列表（默认不安装） =====
# 变量本身只定义包列表，不会把包加入镜像；
# 需要 OP-TEE 测试时，取消上方“批次 8”的注释：
#     IMAGE_INSTALL += "${OPTEE_TEST}"
#
# 启用条件：
#   1) BBLAYERS 已包含 meta-arm/meta-arm 等依赖层；
#      meta-learn 已提供 optee-examples-learn（5.2.10，版本 4.4.0）；
#   2) 目标机型的 MACHINEOVERRIDES 包含 mx9-nxp-bsp（imx93 已包含）；
#      其他机型没有该 override，OPTEE_TEST 保持空字符串；
#   3) lvm2、optee-test、python3-cryptography、optee-examples-learn、openssl
#      仅在取消批次 8 注释后才会安装。
OPTEE_TEST ?= ""
OPTEE_TEST:mx9-nxp-bsp = "lvm2 optee-test python3-cryptography optee-examples-learn openssl"

export IMAGE_BASENAME = "core-image-learn"