package com.deepanshu.uptime_monitor.controller;

import com.deepanshu.uptime_monitor.entity.MonitoringLog;
import com.deepanshu.uptime_monitor.repository.MonitoringLogRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MonitoringLogController {

    private final MonitoringLogRepository monitoringLogRepository;

    public MonitoringLogController(MonitoringLogRepository monitoringLogRepository) {
        this.monitoringLogRepository = monitoringLogRepository;
    }

    @GetMapping("/api/logs")
    public List<MonitoringLog> getLogs() {

        return monitoringLogRepository.findAll();
    }
}
