# 上游 CMakeLists.txt 支持 DEFAULT_ENV_FILE，直接通过 CMake 参数覆盖默认值
EXTRA_OECMAKE:append = " -DDEFAULT_ENV_FILE=/etc/u-boot-imx-initial-env"
