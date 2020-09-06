package com.zhuling.example.config;

import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.github.benmanes.caffeine.cache.CacheLoader;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.zhuling.example.auth.cache.CacheName;
import com.zhuling.example.constant.JwtProperties;
import com.zhuling.example.utils.BasicTools;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @Project example
 * @Author zhuling
 * @Description WEB配置
 * @Date 2020-08-03
 **/
@Configuration
public class WebConfig implements WebMvcConfigurer {


    /**
     * @Author Juling
     * @Date 2020/8/17 17:13
     * @Title 配置基于Guava的缓存caffeineCacheManager
     * @method caffeineCacheManager
     * @Param []
     * @return org.springframework.cache.CacheManager
     **/
    @Bean
    public CacheManager caffeineCacheManager() {
        CaffeineCacheManager caffeineCacheManager = new CaffeineCacheManager();
        Caffeine<Object, Object> caffeine = Caffeine.newBuilder()
                // 设置初始容量
                .initialCapacity(5)
                // 失效策略 写入后按时间失效
                .refreshAfterWrite(JwtProperties.expirationTime, TimeUnit.SECONDS);
        caffeineCacheManager.setCaffeine(caffeine);
        caffeineCacheManager.setCacheLoader(cacheLoader());
        caffeineCacheManager.setCacheNames(CacheName.getCacheNames());
        return caffeineCacheManager;
    }

    @Bean
    public CacheLoader<Object, Object> cacheLoader() {
        return new CacheLoader<Object, Object>() {
            @Nullable
            @Override
            public Object load(@NonNull Object o) throws Exception {
                return null;
            }

            // 达到配置文件中的refreshAfterWrite所指定的时候回触发这个事件方法
            @Nullable
            @Override
            public Object reload(@NonNull Object key, @NonNull Object oldValue) throws Exception {
                return oldValue;
            }
        };
    }

    /**
     * @Author Juling
     * @Title 配置跨域
     * @Date 2020/8/3 02:45
     * @method addCorsMappings
     * @Param [registry]
     * @return void
     **/
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 允许跨域访问的路径
                .allowedOrigins("*") // 允许跨域访问的源
                .allowedMethods("GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS") // 允许请求方法
                .allowCredentials(true) // 是否发送cookie
                .maxAge(3600 * 24). // 预检间隔时间
                allowedHeaders("*"); // 允许头部设置
    }


    /**
     * @Author Juling
     * @Date 2020/8/3 02:48
     * @Title 配置消息转换器:fast-json
     * @method configureMessageConverters
     * @Param [converters]
     * @return void
     **/
    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.removeIf(converter -> converter instanceof MappingJackson2HttpMessageConverter);
        FastJsonHttpMessageConverter converter = new FastJsonHttpMessageConverter(); //1.需要定义一个convert转换消息的对象;
        FastJsonConfig fastJsonConfig = new FastJsonConfig(); // 2:添加fastJson的配置信息;
        fastJsonConfig.setCharset(StandardCharsets.UTF_8);
        fastJsonConfig.setDateFormat("yyyy-MM-dd HH:mm:ss");
        fastJsonConfig.setSerializerFeatures(
                SerializerFeature.QuoteFieldNames,
                SerializerFeature.IgnoreNonFieldGetter,
                SerializerFeature.WriteNullListAsEmpty, // List类型字段为null时输出[]而非null
                SerializerFeature.WriteMapNullValue, // 显示空字段
                SerializerFeature.WriteNullStringAsEmpty, // 字符串类型字段为null时输出""而非null
                SerializerFeature.WriteNullBooleanAsFalse, // Boolean类型字段为null时输出false而null
                SerializerFeature.WriteNullNumberAsZero, // 数值字段如果为null,输出为0,而非null
                SerializerFeature.SkipTransientField, // 指定当属性值为null是是否输出：pro:null
                SerializerFeature.WriteDateUseDateFormat, // 指定当属性值为null是是否输出：pro:null
                SerializerFeature.DisableCircularReferenceDetect); // 指定当属性值为null是是否输出：pro:null

        // 解决fastJson Long类型丢失精度的问题
        SerializeConfig serializeConfig = SerializeConfig.getGlobalInstance();
        serializeConfig.put(BigInteger.class, BasicTools.getInstance());
        serializeConfig.put(Long.class, BasicTools.getInstance());
        serializeConfig.put(Long.TYPE, BasicTools.getInstance());
        fastJsonConfig.setSerializeConfig(serializeConfig);

        // 3.添加支持类型
        List<MediaType> supportedMediaTypes = new ArrayList<>();
        supportedMediaTypes.add(MediaType.APPLICATION_JSON);

        // 4.在convert中添加配置信息.
        converter.setSupportedMediaTypes(supportedMediaTypes);
        converter.setFastJsonConfig(fastJsonConfig);
        converters.add(converter);
    }
}
