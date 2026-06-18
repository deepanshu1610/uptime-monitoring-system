package com.deepanshu.uptime_monitor.controller;

import com.deepanshu.uptime_monitor.entity.Website;
import com.deepanshu.uptime_monitor.service.WebsiteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/websites")
public class WebsiteController {

    private final WebsiteService websiteService;

    public WebsiteController(WebsiteService websiteService) {
        this.websiteService = websiteService;
    }

    @PostMapping
    public Website createWebsite(@RequestBody Website website) {
        return websiteService.createWebsite(website);
    }

    @GetMapping
    public List<Website> getAllWebsites() {
        return websiteService.getAllWebsites();
    }

    @GetMapping("/{id}")
    public Website getWebsiteById(@PathVariable Long id) {
        return websiteService.getWebsiteById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteWebsite(@PathVariable Long id) {

        websiteService.deleteWebsite(id);

        return "website deleted successfully";
    }
}
