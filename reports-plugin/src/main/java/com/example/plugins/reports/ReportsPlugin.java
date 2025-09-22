package com.example.plugins.reports;

import org.pf4j.PluginWrapper;
import org.pf4j.spring.SpringPlugin;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ReportsPlugin extends SpringPlugin {

    public ReportsPlugin(PluginWrapper wrapper) {
        super(wrapper);
    }

    @Override
    public void start() {
        super.start();
        System.out.println("Reports Plugin started!");
    }

    @Override
    public void stop() {
        System.out.println("Reports Plugin stopped!");
        super.stop();
    }

    @Override
    protected ApplicationContext createApplicationContext() {
        // Parent is the host app’s context
        var pluginManager = (org.pf4j.spring.SpringPluginManager) getWrapper().getPluginManager();
        ApplicationContext parent = pluginManager.getApplicationContext();

        // Create a child context for this plugin
        AnnotationConfigApplicationContext pluginContext = new AnnotationConfigApplicationContext();
        pluginContext.setParent(parent);
        pluginContext.setClassLoader(getWrapper().getPluginClassLoader());
        pluginContext.register(ReportsConfiguration.class); // plugin @Configuration
        pluginContext.refresh();
        return pluginContext;
    }
}