# 控制审计日志上限，避免 auditd 在 tmpfs /var/log 中占用过多内存。
do_install:append() {
    sed -i -e 's/^max_log_file[[:space:]]*=.*/max_log_file = 4/' \
           -e 's/^num_logs[[:space:]]*=.*/num_logs = 3/' \
           ${D}${sysconfdir}/audit/auditd.conf
}
