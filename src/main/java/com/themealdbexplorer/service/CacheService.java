package com.themealdbexplorer.service;

import com.themealdbexplorer.config.CacheConfig;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@ApplicationScoped
public class CacheService {
    
    @Inject
    CacheConfig cacheConfig;
    
    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    
    public CacheService() {
        scheduler.scheduleAtFixedRate(this::cleanupExpiredEntries, 60, 60, TimeUnit.SECONDS);
    }
    
    @PreDestroy
    public void cleanup() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
    public <T> T get(String key, Class<T> type) {
        if (!cacheConfig.enabled()) {
            return null;
        }
        
        CacheEntry entry = cache.get(key);
        if (entry == null) {
            return null;
        }
        
        if (entry.isExpired()) {
            cache.remove(key);
            return null;
        }
        
        @SuppressWarnings("unchecked")
        T value = (T) entry.getValue();
        return value;
    }
    
    public void put(String key, Object value) {
        put(key, value, cacheConfig.defaultTtlSeconds());
    }
    
    public void put(String key, Object value, long ttlSeconds) {
        if (!cacheConfig.enabled()) {
            return;
        }
        
        if (cache.size() >= cacheConfig.maxSize() && !cache.containsKey(key)) {
            evictOldestEntry();
        }
        
        long expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000L);
        cache.put(key, new CacheEntry(value, expiryTime));
    }
    
    public void evict(String key) {
        cache.remove(key);
    }
    
    public void clear() {
        cache.clear();
    }
    
    public long size() {
        return cache.size();
    }
    
    private void evictOldestEntry() {
        String oldestKey = null;
        long oldestTime = Long.MAX_VALUE;
        
        for (Map.Entry<String, CacheEntry> entry : cache.entrySet()) {
            if (entry.getValue().getExpiryTime() < oldestTime) {
                oldestTime = entry.getValue().getExpiryTime();
                oldestKey = entry.getKey();
            }
        }
        
        if (oldestKey != null) {
            cache.remove(oldestKey);
        }
    }
    
    private void cleanupExpiredEntries() {
        long now = System.currentTimeMillis();
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired(now));
    }
    
    private static class CacheEntry {
        private final Object value;
        private final long expiryTime;
        
        public CacheEntry(Object value, long expiryTime) {
            this.value = value;
            this.expiryTime = expiryTime;
        }
        
        public Object getValue() {
            return value;
        }
        
        public long getExpiryTime() {
            return expiryTime;
        }
        
        public boolean isExpired() {
            return isExpired(System.currentTimeMillis());
        }
        
        public boolean isExpired(long currentTime) {
            return currentTime > expiryTime;
        }
    }
}

