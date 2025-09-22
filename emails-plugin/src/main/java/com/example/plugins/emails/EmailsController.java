package com.example.plugins.emails;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/emails")
@CrossOrigin(origins = "*")
public class EmailsController {

    @GetMapping
    public Map<String, Object> listEmails() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Emails plugin is working!");
        response.put("emails", Arrays.asList(
            Map.of("id", 1, "subject", "Welcome Email", "recipient", "user@example.com", "status", "sent"),
            Map.of("id", 2, "subject", "Password Reset", "recipient", "admin@example.com", "status", "pending"),
            Map.of("id", 3, "subject", "Monthly Newsletter", "recipient", "subscribers@example.com", "status", "draft")
        ));
        response.put("total", 3);
        response.put("plugin", "emails-plugin");
        return response;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getEmail(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("subject", "Email " + id);
        response.put("recipient", "user" + id + "@example.com");
        response.put("status", "sent");
        response.put("sentAt", LocalDateTime.now().minusHours(2));
        response.put("plugin", "emails-plugin");
        return response;
    }

    @PostMapping("/send")
    public Map<String, Object> sendEmail(@RequestBody Map<String, Object> emailData) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", System.currentTimeMillis());
        response.put("status", "queued");
        response.put("message", "Email queued for sending");
        response.putAll(emailData);
        response.put("queuedAt", LocalDateTime.now());
        response.put("plugin", "emails-plugin");
        return response;
    }

    @GetMapping("/templates")
    public Map<String, Object> getEmailTemplates() {
        Map<String, Object> response = new HashMap<>();
        response.put("templates", Arrays.asList(
            Map.of("id", 1, "name", "Welcome Template", "type", "welcome"),
            Map.of("id", 2, "name", "Reset Password Template", "type", "reset"),
            Map.of("id", 3, "name", "Newsletter Template", "type", "newsletter")
        ));
        response.put("total", 3);
        response.put("plugin", "emails-plugin");
        return response;
    }

    @GetMapping("/stats")
    public Map<String, Object> getEmailStats() {
        Map<String, Object> response = new HashMap<>();
        response.put("totalSent", 1250);
        response.put("sentToday", 89);
        response.put("pending", 15);
        response.put("failed", 3);
        response.put("openRate", "45.2%");
        response.put("clickRate", "12.8%");
        response.put("plugin", "emails-plugin");
        return response;
    }
}