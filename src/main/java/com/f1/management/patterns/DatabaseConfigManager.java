package com.f1.management.patterns;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class DatabaseConfigManager {
    
    private static DatabaseConfigManager instance;
    private final Map<String, String> configuration;
    
    private DatabaseConfigManager() {
        this.configuration = new HashMap<>();
        loadDefaultConfiguration();
    }
    
    public static synchronized DatabaseConfigManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConfigManager();
        }
        return instance;
    }
    
    private void loadDefaultConfiguration() {
        configuration.put("db.url", "jdbc:h2:mem:f1db");
        configuration.put("db.username", "sa");
        configuration.put("db.password", "");
        configuration.put("db.driver", "org.h2.Driver");
        configuration.put("app.name", "F1 Management System");
        configuration.put("app.version", "1.0.0");
        configuration.put("max.pool.size", "10");
    }
    
    public String getProperty(String key) {
        return configuration.get(key);
    }
    
    public void setProperty(String key, String value) {
        configuration.put(key, value);
    }
    
    public Map<String, String> getAllProperties() {
        return new HashMap<>(configuration);
    }
}
