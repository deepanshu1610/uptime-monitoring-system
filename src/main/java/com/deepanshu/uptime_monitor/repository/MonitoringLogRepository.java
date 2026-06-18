package com.deepanshu.uptime_monitor.repository;

import com.deepanshu.uptime_monitor.entity.MonitoringLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitoringLogRepository
        extends JpaRepository<MonitoringLog, Long> {
}
