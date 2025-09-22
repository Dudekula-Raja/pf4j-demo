package com.example.plugins.api;

import org.pf4j.ExtensionPoint;
import org.springframework.web.servlet.function.RouterFunction;

import java.util.List;

public interface PluginEndpoint extends ExtensionPoint {
    default List<Object> mvcControllers() { 
        return List.of(); 
    }

    default List<RouterFunction<?>> reactiveRoutes() { 
        return List.of(); 
    }
}