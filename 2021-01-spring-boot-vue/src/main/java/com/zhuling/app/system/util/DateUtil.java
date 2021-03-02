package com.zhuling.app.system.util;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @className: DateUtil
 * @description: TODO
 * @author: liuzh
 * @date: 2021/2/28
 **/
@Slf4j
public class DateUtil {
    public static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd HH:mm:ss");

    public static String dateToStr(LocalDateTime localDateTime,DateTimeFormatter pattern) {
        try {
            return localDateTime.format(pattern);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
