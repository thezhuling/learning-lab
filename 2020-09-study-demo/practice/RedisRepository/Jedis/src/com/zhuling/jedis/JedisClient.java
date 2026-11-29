package com.zhuling.jedis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisSentinelPool;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * @program: Jedis
 * @description:
 * @author: Zhuling
 * @create: 2019-12-21 00:33
 */
public class JedisClient {
    public static void main(String[] args) throws Exception {
//        jedisPool();
        testSentinel();
    }

    public static void jedisPool() {
        JedisPool pool = new JedisPool("localhost", 6379);
        Jedis jedis = pool.getResource();
        Long s1 = jedis.del("s1");
        System.out.println(s1);
        jedis.close();
        pool.close();
    }

    /**
     * 模拟主Redis服务器挂掉是否启用哨兵模式
     */
    public static void testSentinel() throws Exception {
        Set<String> hosts = new HashSet<>();
        hosts.add("127.0.0.1:26380");
        JedisSentinelPool jedisSentinelPool = new JedisSentinelPool("mymaster", hosts);
        Jedis jedis = null;
        for (int i = 0; i < 20; i++) {
            Thread.sleep(5000);
            try {
                jedis = jedisSentinelPool.getResource();
                String v = randomString(4);
                jedis.set("hello", v);

                System.out.println(v + "-->" + jedis.get("hello").equals(v));

            } catch (Exception e) {
                System.out.println(" [ exception happened]" + e);
            }
        }
    }

    private static String randomString(int length) {
        String base = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int number = random.nextInt(base.length());
            sb.append(base.charAt(number));
        }
        return sb.toString();
    }
}
