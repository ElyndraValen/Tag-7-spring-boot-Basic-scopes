package com.javafleet.scopes.controller;

import com.javafleet.scopes.service.ApplicationStatistics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Zeigt die Application-Scoped Statistiken (Blog Schritt 6.1) unter /admin/stats.
 */
@Controller
@RequiredArgsConstructor
public class AdminController {

    private final ApplicationStatistics statistics;

    @GetMapping("/admin/stats")
    public String stats(Model model) {
        statistics.incrementRequests();
        model.addAttribute("totalRequests", statistics.getTotalRequests());
        model.addAttribute("totalPersonsCreated", statistics.getTotalPersonsCreated());
        model.addAttribute("uptimeSeconds", statistics.getUptime().toSeconds());
        return "admin-stats";
    }
}
