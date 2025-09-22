package com.example.plugins.reports;

import com.example.plugins.api.PluginEndpoint;
import org.pf4j.Extension;

import java.util.List;

@Extension
public class ReportsEndpoint implements PluginEndpoint {

    @Override
    public List<Object> mvcControllers() {
        return List.of(new ReportsController());
    }
}