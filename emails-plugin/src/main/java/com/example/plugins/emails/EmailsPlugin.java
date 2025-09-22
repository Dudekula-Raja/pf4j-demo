package com.example.plugins.emails;

import org.pf4j.PluginWrapper;
import org.pf4j.spring.SpringPlugin;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmailsPlugin extends SpringPlugin {

    public EmailsPlugin(PluginWrapper wrapper) {
        super(wrapper);
    }

    @Override
    public void start() {
        super.start();
        System.out.println("Emails Plugin started!");
    }

    @Override
    public void stop() {
        System.out.println("Emails Plugin stopped!");
        super.stop();
    }

    @Override
    protected ApplicationContext createApplicationContext() {
        var pluginManager = (org.pf4j.spring.SpringPluginManager) getWrapper().getPluginManager();
        ApplicationContext parent = pluginManager.getApplicationContext();

        AnnotationConfigApplicationContext pluginContext = new AnnotationConfigApplicationContext();
        pluginContext.setParent(parent);
        pluginContext.setClassLoader(getWrapper().getPluginClassLoader());
        // Register this plugin's own @Configuration
        pluginContext.register(EmailsConfiguration.class);
        pluginContext.refresh();
        return pluginContext;
    }
}
