package com.themealdbexplorer.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

@ConfigMapping(prefix = "themealdb.api")
public interface TheMealDBConfig {
    @WithDefault("https://www.themealdb.com/api/json/v1")
    String baseUrl();
    
    @WithDefault("1")
    String key();
}

