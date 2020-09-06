package com.zhuling.example;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.mapper.UserMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@RunWith(SpringRunner.class)
public class ExampleApplicationTests {
    @Resource
    public UserMapper userMapper;
    @Test
    public void test() {
        JSONObject zhuling = userMapper.getUserByName("zhuling");
        System.out.println(zhuling);
    }
}
