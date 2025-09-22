package com.example.plugins.leads;

import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/leads")
@CrossOrigin(origins = "*")
public class LeadsController {

    @GetMapping
    public Map<String, Object> listLeads() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Leads plugin is working!");
        response.put("leads", Arrays.asList(
            Map.of("id", 1, "name", "John Doe", "email", "john@example.com", "status", "new"),
            Map.of("id", 2, "name", "Jane Smith", "email", "jane@example.com", "status", "contacted"),
            Map.of("id", 3, "name", "Bob Johnson", "email", "bob@example.com", "status", "qualified")
        ));
        response.put("total", 3);
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getLead(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", "Lead " + id);
        response.put("email", "lead" + id + "@example.com");
        response.put("status", "active");
        response.put("plugin", "leads-plugin");
        return response;
    }

    @PostMapping
    public Map<String, Object> createLead(@RequestBody Map<String, Object> leadData) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", System.currentTimeMillis());
        response.putAll(leadData);
        response.put("status", "created");
        response.put("plugin", "leads-plugin");
        return response;
    }

    @GetMapping("/stats")
    public Map<String, Object> getLeadStats() {
        Map<String, Object> response = new HashMap<>();
        response.put("total", 150);
        response.put("new", 45);
        response.put("contacted", 65);
        response.put("qualified", 40);
        response.put("plugin", "leads-plugin");
        return response;
    }
}