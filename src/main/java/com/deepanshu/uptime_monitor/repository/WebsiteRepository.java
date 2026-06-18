package com.deepanshu.uptime_monitor.repository;

import com.deepanshu.uptime_monitor.entity.Website;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WebsiteRepository extends JpaRepository<Website, Long> {

}
