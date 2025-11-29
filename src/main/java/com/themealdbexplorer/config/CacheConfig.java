package com.themealdbexplorer.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

@ConfigMapping(prefix = "cache")
public interface CacheConfig {
    @WithDefault("true")
    boolean enabled();
    
    @WithDefault("memory")
    String type();
    
    @WithDefault("3600")
    long defaultTtlSeconds();
    
    @WithDefault("1000")
    long maxSize();
}

