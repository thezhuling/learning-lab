package com.zhuling.example.auth.cache;

/**
 * @Project Example
 * @Author Juling
 * @Description Cache接口
 * @Date 2020/8/5 23:10
 **/
public interface Cache {
    <T> T get(CacheName cacheName, String key, Class<T> clazz);

    void put(CacheName cacheName, String key, Object value);

    void remove(CacheName cacheName, String key);
}
