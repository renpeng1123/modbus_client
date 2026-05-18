package com.client.commons.cache;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 认证 Cache
 *
 */
@Component
@AllArgsConstructor
public class SystemCache {
    private final RedisCache redisCache;

    public void saveCsvName(String csvName) {
        String key = RedisKeys.getPeriod();
        redisCache.set(key, csvName);
    }

    public String getCsvName() {
        String key = RedisKeys.getPeriod();;
        return (String) redisCache.get(key);
    }

    public void deleteCsvName() {
        String key = RedisKeys.getPeriod();;
        redisCache.delete(key);
    }




}
