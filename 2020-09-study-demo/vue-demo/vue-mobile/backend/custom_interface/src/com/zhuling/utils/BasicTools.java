package com.zhuling.utils;

import org.apache.log4j.Logger;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * @program: bookstore
 * @description: 常用方法
 * @author: Zhuling
 * @create: 2019-05-28 22:06
 */
public class BasicTools {

    private static Logger logger = Logger.getLogger(BasicTools.class);

    private BasicTools() {
    }

    /**
     * 获得服务器时间
     *
     * @param arg0 时间格式：如yyyy-MM-dd HH:mm:ss
     * @return java.lang.String
     */
    public static String getForDate(String arg0) {
        String formatData = "";
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(arg0);
            Calendar rightNow = Calendar.getInstance();
            formatData = sdf.format(rightNow.getTime());
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return formatData;
    }

    /**
     * 获取详细错误信息
     *
     * @param t 异常类
     * @return
     */
    public static String getErrorInfo(Throwable t) {
        String errorInfo = "";
        StringWriter stringWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(stringWriter);
        try {
            t.printStackTrace(writer);
            StringBuffer buffer = stringWriter.getBuffer();
            errorInfo = buffer.toString();
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        } finally {
            try {
                writer.close();
                stringWriter.close();
            } catch (IOException e) {
                logger.error(getErrorInfo(e));
            }
        }
        return errorInfo;
    }
}
