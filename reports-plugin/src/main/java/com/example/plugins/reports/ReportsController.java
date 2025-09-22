package com.example.plugins.reports;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reports")
@CrossOrigin(origins = "*")
public class ReportsController {

    @GetMapping
    public Map<String, Object> listReports() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Reports plugin is working!");
        response.put("reports", Arrays.asList(
            Map.of("id", 1, "name", "Monthly Sales Report", "type", "sales", "status", "ready"),
            Map.of("id", 2, "name", "User Activity Report", "type", "activity", "status", "generating"),
            Map.of("id", 3, "name", "Financial Summary", "type", "finance", "status", "ready")
        ));
        response.put("total", 3);
        response.put("plugin", "reports-plugin");
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getReport(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", "Report " + id);
        response.put("type", "custom");
        response.put("status", "ready");
        response.put("generatedAt", LocalDateTime.now());
        response.put("plugin", "reports-plugin");
        return response;
    }

    @PostMapping("/generate")
    public Map<String, Object> generateReport(@RequestBody Map<String, Object> reportConfig) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", System.currentTimeMillis());
        response.put("status", "generating");
        response.put("message", "Report generation started");
        response.putAll(reportConfig);
        response.put("estimatedTime", "5 minutes");
        response.put("plugin", "reports-plugin");
        return response;
    }

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> response = new HashMap<>();
        response.put("totalReports", 127);
        response.put("generatedToday", 15);
        response.put("pending", 3);
        response.put("failed", 1);
        response.put("plugin", "reports-plugin");
        return response;
    }
}