package com.example.core.web.plugin;

import com.example.core.service.PluginRuntimeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.SmartLifecycle;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PluginEndpointRegistrar implements SmartLifecycle {

    private static final Logger log = LoggerFactory.getLogger(PluginEndpointRegistrar.class);

    private final ApplicationContext applicationContext;
    private final ConfigurableBeanFactory beanFactory;
    private final RequestMappingHandlerMapping mapping;
    private final PluginRuntimeService runtimeService;

    private final Set<String> registered = ConcurrentHashMap.newKeySet();
    private volatile boolean running = false;

    public PluginEndpointRegistrar(ApplicationContext applicationContext,
                                   ConfigurableBeanFactory beanFactory,
                                   RequestMappingHandlerMapping mapping,
                                   PluginRuntimeService runtimeService) {
        this.applicationContext = applicationContext;
        this.beanFactory = beanFactory;
        this.mapping = mapping;
        this.runtimeService = runtimeService;
    }

    @Override
    public void start() {
        boolean added = false;
        for (Object controller : runtimeService.getPluginMvcControllers()) {
            String beanName = controller.getClass().getName();
            // Only register plugin controllers that are not already present
            if (!applicationContext.containsBean(beanName) && registered.add(beanName)) {
                log.info("Registering plugin controller: {}", beanName);
                beanFactory.registerSingleton(beanName, controller);
                added = true;
            }
        }
        if (added) {
            // Refresh mappings only when new controllers have been registered
            mapping.afterPropertiesSet();
            log.info("Plugin controllers registered and mappings refreshed");
        } else {
            log.info("No new plugin controllers to register; skipping mapping refresh");
        }
        running = true;
    }

    @Override public void stop() { running = false; }
    @Override public boolean isRunning() { return running; }
    @Override public int getPhase() { return Integer.MAX_VALUE; }
}
