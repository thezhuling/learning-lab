package com.zhuling.app.zaizao;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * @className: Test
 * @description: TODO
 * @author: liuzh
 * @date: 2021/2/28
 **/

public class Test {
    public static String TIME_PATTERN_24 = "HH:mm:ss";

    @org.junit.jupiter.api.Test
    public void test() {
        LocalTime localTime = LocalTime.parse(LocalTime.now().toString(), DateTimeFormatter.ISO_TIME);
        System.out.println(localTime);
    }
}
