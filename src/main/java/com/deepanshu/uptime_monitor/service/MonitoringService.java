package com.deepanshu.uptime_monitor.service;

import com.deepanshu.uptime_monitor.entity.MonitoringLog;
import com.deepanshu.uptime_monitor.entity.Website;
import com.deepanshu.uptime_monitor.repository.MonitoringLogRepository;
import com.deepanshu.uptime_monitor.repository.WebsiteRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MonitoringService {

    private final WebsiteRepository websiteRepository;
    private final MonitoringLogRepository monitoringLogRepository;
    private final RestTemplate restTemplate;

    public MonitoringService(WebsiteRepository websiteRepository, RestTemplate restTemplate, MonitoringLogRepository monitoringLogRepository) {
        this.websiteRepository = websiteRepository;
        this.monitoringLogRepository = monitoringLogRepository;
        this.restTemplate = restTemplate;
    }

    @Scheduled(fixedRate = 30000)
    public void testScheduler() {

        System.out.println("Monitoring job running...");

        List<Website> websites = websiteRepository.findAll();

        for (Website website : websites) {

            try {

                long startTime = System.currentTimeMillis();

                restTemplate.getForObject(
                        website.getUrl(),
                        String.class
                );

                long endTime = System.currentTimeMillis();

                long responseTime = endTime - startTime;

                System.out.println(
                        website.getUrl()
                        + " UP | "
                        + responseTime + " ms"
                );

                MonitoringLog log = new MonitoringLog();

                log.setWebsiteUrl(website.getUrl());
                log.setStatus("UP");
                log.setResponseTime(responseTime);

                monitoringLogRepository.save(log);
            } catch (Exception e) {
                System.out.println(
                        website.getUrl()
                        + " DOWN | "
                );

                MonitoringLog log = new MonitoringLog();

                log.setWebsiteUrl(website.getUrl());
                log.setStatus("DOWN");
                log.setResponseTime(null);

                monitoringLogRepository.save(log);
            }
        }
    }
}
