package com.example.core.service;

import com.example.plugins.api.PluginEndpoint;
import com.example.plugins.api.PluginInfoDTO;
import org.pf4j.PluginManager;
import org.pf4j.PluginState;
import org.pf4j.PluginWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PluginRuntimeService {

    private static final Logger logger = LoggerFactory.getLogger(PluginRuntimeService.class);
    private final PluginManager pluginManager;

    public PluginRuntimeService(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    public List<PluginInfoDTO> list() {
        return pluginManager.getPlugins().stream().map(pluginWrapper -> {
            PluginInfoDTO dto = new PluginInfoDTO();
            dto.pluginId = pluginWrapper.getPluginId();
            dto.state = pluginWrapper.getPluginState().toString();
            dto.version = pluginWrapper.getDescriptor().getVersion();
            dto.pluginPath = pluginWrapper.getPluginPath() != null ? 
                pluginWrapper.getPluginPath().toString() : "";
            return dto;
        }).collect(Collectors.toList());
    }

    public String load(Path pluginPath) {
        try {
            logger.info("Loading plugin from path: {}", pluginPath);
            String pluginId = pluginManager.loadPlugin(pluginPath);
            if (pluginId != null) {
                pluginManager.startPlugin(pluginId);
                logger.info("Plugin loaded and started successfully: {}", pluginId);
                return pluginId;
            } else {
                throw new RuntimeException("Failed to load plugin from path: " + pluginPath);
            }
        } catch (Exception e) {
            logger.error("Error loading plugin from path: " + pluginPath, e);
            throw new RuntimeException("Failed to load plugin", e);
        }
    }

    public boolean unload(String pluginId) {
        try {
            PluginWrapper wrapper = pluginManager.getPlugin(pluginId);
            if (wrapper == null) {
                logger.warn("Plugin not found: {}", pluginId);
                return false;
            }

            if (wrapper.getPluginState() == PluginState.STARTED) {
                pluginManager.stopPlugin(pluginId);
                logger.info("Plugin stopped: {}", pluginId);
            }

            boolean unloaded = pluginManager.unloadPlugin(pluginId);
            if (unloaded) {
                logger.info("Plugin unloaded successfully: {}", pluginId);
            }
            return unloaded;
        } catch (Exception e) {
            logger.error("Error unloading plugin: " + pluginId, e);
            return false;
        }
    }

    public List<Object> getPluginMvcControllers() {
        return pluginManager.getExtensions(PluginEndpoint.class).stream()
            .flatMap(endpoint -> endpoint.mvcControllers().stream())
            .collect(Collectors.toList());
    }
}