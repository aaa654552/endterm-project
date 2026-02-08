package com.f1.management.patterns;

import org.springframework.stereotype.Component;

@Component
public class ApplicationConfig {
    
    private static ApplicationConfig instance;
    
    private final String applicationName = "F1 Management System";
    private final String version = "1.0.0";
    private final String environment = "development";
    
    private ApplicationConfig() {
    }
    
    public static synchronized ApplicationConfig getInstance() {
        if (instance == null) {
            instance = new ApplicationConfig();
        }
        return instance;
    }
    
    public String getApplicationName() {
        return applicationName;
    }
    
    public String getVersion() {
        return version;
    }
    
    public String getEnvironment() {
        return environment;
    }
    
    public String getFullApplicationInfo() {
        return String.format("%s v%s (%s)", applicationName, version, environment);
    }
}
