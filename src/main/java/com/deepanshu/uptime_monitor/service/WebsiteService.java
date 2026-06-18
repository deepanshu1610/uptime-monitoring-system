package com.deepanshu.uptime_monitor.service;

import com.deepanshu.uptime_monitor.entity.Website;
import com.deepanshu.uptime_monitor.repository.WebsiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WebsiteService {

    private final WebsiteRepository websiteRepository;

    public WebsiteService(WebsiteRepository websiteRepository) {
        this.websiteRepository = websiteRepository;
    }

    public Website createWebsite(Website website) {
        return websiteRepository.save(website);
    }

    public List<Website> getAllWebsites() {
        return websiteRepository.findAll();
    }

    public Website getWebsiteById(Long id) {
        return websiteRepository.findById(id).orElse(null);
    }

    public void deleteWebsite(Long id) {
        websiteRepository.deleteById(id);
    }
}
