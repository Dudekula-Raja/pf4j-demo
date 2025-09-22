package com.example.plugins.api;

public class PluginInfoDTO {
    public String pluginId;
    public String state;
    public String version;
    public String pluginPath;

    public PluginInfoDTO() {}

    // Getters and setters
    public String getPluginId() { return pluginId; }
    public void setPluginId(String pluginId) { this.pluginId = pluginId; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getPluginPath() { return pluginPath; }
    public void setPluginPath(String pluginPath) { this.pluginPath = pluginPath; }
}