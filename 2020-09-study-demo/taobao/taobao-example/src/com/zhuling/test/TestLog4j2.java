package com.zhuling.test;

import com.alibaba.fastjson.JSONObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-11-24 19:20
 */
public class TestLog4j2 {
    private static final Logger logger = LogManager.getLogger(TestLog4j2.class);
    public static void main(String[] args) {
        JSONObject jsonObject = new JSONObject();
        System.out.println(jsonObject.isEmpty());
    }
}
