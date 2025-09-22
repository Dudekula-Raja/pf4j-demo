package com.example.plugins.leads;

import com.example.plugins.api.PluginEndpoint;
import org.pf4j.Extension;

import java.util.List;

@Extension
public class LeadsEndpoint implements PluginEndpoint {

    @Override
    public List<Object> mvcControllers() {
        return List.of(new LeadsController());
    }
}