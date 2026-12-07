package com.javafleet.scopes.service;

import jakarta.annotation.PostConstruct;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

/**
 * Application Scope (Blog Schritt 6.1): app-weite Statistiken, alle User sehen dieselben Werte.
 */
@Slf4j
@Component
@Scope(value = WebApplicationContext.SCOPE_APPLICATION)
public class ApplicationStatistics {

    private final AtomicLong totalRequests = new AtomicLong(0);
    private final AtomicLong totalPersonsCreated = new AtomicLong(0);
    private final LocalDateTime startTime = LocalDateTime.now();

    @PostConstruct
    public void init() {
        log.info("ApplicationStatistics initialized");
    }

    public void incrementRequests() {
        totalRequests.incrementAndGet();
    }

    public void incrementPersonsCreated() {
        totalPersonsCreated.incrementAndGet();
    }

    public long getTotalRequests() {
        return totalRequests.get();
    }

    // nicht im Blog-Listing: Getter, damit /admin/stats den Zähler anzeigen kann
    public long getTotalPersonsCreated() {
        return totalPersonsCreated.get();
    }

    public Duration getUptime() {
        return Duration.between(startTime, LocalDateTime.now());
    }
}
