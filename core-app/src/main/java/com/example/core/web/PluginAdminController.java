package com.example.core.web;

import com.example.core.service.PluginRuntimeService;
import com.example.plugins.api.PluginInfoDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/plugins")
@CrossOrigin(origins = "*")
public class PluginAdminController {

    private static final Logger logger = LoggerFactory.getLogger(PluginAdminController.class);
    private final PluginRuntimeService runtimeService;

    public PluginAdminController(PluginRuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @GetMapping("/list")
    public ResponseEntity<List<PluginInfoDTO>> list() {
        List<PluginInfoDTO> plugins = runtimeService.list();
        logger.info("Listing {} plugins", plugins.size());
        return ResponseEntity.ok(plugins);
    }

    @PostMapping("/load")
    public ResponseEntity<Map<String, String>> load(@RequestParam("path") String path) {
        try {
            String pluginId = runtimeService.load(Path.of(path));
            Map<String, String> response = new HashMap<>();
            response.put("pluginId", pluginId);
            response.put("status", "loaded");
            response.put("message", "Plugin loaded successfully");
            logger.info("Plugin loaded via REST API: {}", pluginId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Failed to load plugin from path: " + path, e);
            Map<String, String> response = new HashMap<>();
            response.put("error", "Failed to load plugin");
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/unload")
    public ResponseEntity<Map<String, Object>> unload(@RequestParam("pluginId") String pluginId) {
        try {
            boolean success = runtimeService.unload(pluginId);
            Map<String, Object> response = new HashMap<>();
            response.put("pluginId", pluginId);
            response.put("unloaded", success);
            response.put("status", success ? "unloaded" : "failed");
            response.put("message", success ? "Plugin unloaded successfully" : "Failed to unload plugin");
            logger.info("Plugin unload via REST API: {} - {}", pluginId, success);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Failed to unload plugin: " + pluginId, e);
            Map<String, Object> response = new HashMap<>();
            response.put("pluginId", pluginId);
            response.put("unloaded", false);
            response.put("error", "Failed to unload plugin");
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}