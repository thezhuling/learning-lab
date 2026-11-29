package com.zhuling.tools;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * 在项目中常用的方法
 */
public class BasicsTools {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    private BasicsTools() {
    }

    /**
     * 使用java正则表达式去掉多余的.与0
     *
     * @param s
     * @return
     */
    public static String subZeroAndDot(String s) {
        if (s.indexOf(".") > 0) {
            s = s.replaceAll("0+?$", "");//去掉多余的0
            s = s.replaceAll("[.]$", "");//如最后一位是.则去掉
        }
        return s;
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
     * String类型的时间格式转化
     *
     * @param arg0 String时间
     * @param arg1 时间格式：如yyyy-MM-dd HH:mm:ss
     * @return java.lang.String
     */
    public static String dataFormatToStrig(String arg0, String arg1) {
        String DataStr = "";
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(arg1);
            DataStr = sdf.format(arg0);
        } catch (IllegalArgumentException e) {
            logger.error(getErrorInfo(e));
        }
        return DataStr;
    }

    /**
     * String时间转换Date时间
     *
     * @param arg0 String类型时间
     * @param arg1 时间格式：如yyyy-MM-dd HH:mm:ss
     * @return java.util.Date
     * @throws ParseException
     */
    public static Date dataFormatToData(String arg0, String arg1) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(arg1);
        Date date = sdf.parse(arg0);
        return date;
    }

    /**
     * String时间转换Timestamp时间
     *
     * @param arg0 时间
     * @param arg1 时间格式： 如yyyy-MM-dd HH:mm:ss
     * @return
     */
    public static Timestamp dataFormatToTimestamp(String arg0, String arg1) {
        DateFormat dateFormat = new SimpleDateFormat(arg1, Locale.ENGLISH);// 设定格式
        dateFormat.setLenient(false);
        Date timeDate = null;
        try {
            timeDate = dateFormat.parse(arg0);
        } catch (ParseException e) {
            logger.error(getErrorInfo(e));
        }
        return new Timestamp(timeDate.getTime());
    }

    /**
     * 自动生成32位的UUid，对应数据库的主键id进行插入用。
     *
     * @return
     */
    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 时间比较大小
     *
     * @param arg0 时间1：
     * @param arg1 时间2
     * @param arg2 时间格式： 如yyyy-MM-dd HH:mm:ss
     * @return int 0等于、1小于 、2是大于
     */
    public static int timeComparison(String arg0, String arg1, String arg2) {
        int type = 0;
        DateFormat df = new SimpleDateFormat(arg2);
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        try {
            c1.setTime(df.parse(arg0));
            c2.setTime(df.parse(arg1));
        } catch (ParseException e) {
            logger.error(getErrorInfo(e));
        }
        int result = c1.compareTo(c2);
        if (result == 0)
            type = 0;
        else if (result < 0)
            type = 1;
        else
            type = 2;
        return type;
    }

    /**
     * Date时间转换String时间
     *
     * @param arg0 Date类型时间
     * @param arg1 时间格式： 如yyyy-MM-dd HH:mm:ss
     * @return java.lang.String
     */
    public static String getDatetostr(Date arg0, String arg1) {
        String dataStr = "";
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(arg1);
            dataStr = sdf.format(arg0);
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return dataStr;
    }


    /**
     * 生成随机数
     *
     * @param arg0   boolean类型值 true：生成随机英文字母和数字混合字符串 false：生成随机数字字符串
     * @param num    int类型值： 生成的随机数位数
     * @param random java.util.Random
     * @return
     */
    public static String getUuid(boolean arg0, int num, Random random) {
        String sRand = "";
        try {
            if (num > 0) {
                if (arg0) {
                    char[] engdigit = {'1', '2', '3', '4', '5', '6', '6', '9', 'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm'};
                    for (int i = 0; i < num; i++) {
                        sRand += String.valueOf(engdigit[random.nextInt(engdigit.length)]);
                    }
                } else {
                    char[] engdigit = {'1', '2', '3', '4', '5', '6', '6', '9'};
                    for (int i = 0; i < num; i++) {
                        sRand += String.valueOf(engdigit[random.nextInt(engdigit.length)]);
                    }
                }
            } else {
                logger.info("您所要生成的位数必须大于0");
            }
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return sRand;
    }

    /**
     * 获取之间范围的随机数字
     *
     * @param num      int类型值： 生成的随机数位数
     * @param random   java.util.Random
     * @param engdigit 随机范围
     * @return
     */
    public static int getUuid(int num, Random random, int[] engdigit) {
        int sRand = 0;
        try {
            if (num > 0) {
                for (int i = 0; i < num; i++) {
                    sRand = engdigit[random.nextInt(engdigit.length)];
                }
            } else {
                logger.info("toolsImp类中getUuid方法");
            }
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return sRand;
    }

    /**
     * 获取任意范围的随机数
     *
     * @param startNum
     * @param endNum
     * @param random
     * @return
     */
    public static int getUuid(int startNum, int endNum, Random random) {
        return random.nextInt(endNum) % (endNum - startNum + 1) + startNum;
    }

    /**
     * 字符编码转换
     *
     * @param string 需要转换的值
     * @param coding 需要转换的编码：如UTF-8
     * @return
     */
    public static String getCoding(String string, String coding) {
        String pageEncoding = "";
        try {
            pageEncoding = new String(string.getBytes("iso-8859-1"), coding);
        } catch (UnsupportedEncodingException e) {
            logger.error(getErrorInfo(e));
        }
        return pageEncoding;
    }

    /**
     * 字符编码转换
     *
     * @param string 需要转换的值
     * @param coding 需要转换的编码：如UTF-8
     * @return
     */
    public static String getCoding(byte[] string, String coding) {
        String pageEncoding = "";
        try {
            pageEncoding = new String(string, coding);
        } catch (UnsupportedEncodingException e) {
            logger.error(getErrorInfo(e));
        }
        return pageEncoding;
    }

    /**
     * 去掉重复值 参数列表
     *
     * @param obj Object类型的数组
     * @return Object类型的数组
     */
    public static Object getRemoveRepeated(Object[] obj) {
        if (obj != null) {
            Set s = new HashSet();
            for (int i = 0; i < obj.length; i++)
                s.add(obj[i]);
            obj = new Object[s.size()];
            s.toArray(obj);
            return obj;
        } else {
            logger.info("参数不能为空");
            return null;
        }
    }

    /**
     * 给定一个日期型字符串，返回加减n天后的日期型字符串
     *
     * @param basicDate 日期
     * @param n         加减天数
     * @return String(yyyy - mm - dd)
     */
    public static String nDaysAfterOneDateString(String basicDate, int n) {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date tmpDate = null;
        try {
            tmpDate = df.parse(basicDate);
        } catch (Exception e) {
            logger.error("日期型字符串格式错误", e);
        }
        long nDay = (tmpDate.getTime() / (24 * 60 * 60 * 1000) + 1 + n) * (24 * 60 * 60 * 1000);
        tmpDate.setTime(nDay);

        return df.format(tmpDate);
    }

    /**
     * 获取指定日期是星期几
     *
     * @param dt date类型时间
     * @return java.lang.String 1-7 代表星期几
     */
    public static String getWeekOfDate(Date dt) {
        String[] weekDays = {"7", "1", "2", "3", "4", "5", "6"};
        Calendar cal = Calendar.getInstance();
        cal.setTime(dt);

        int w = cal.get(Calendar.DAY_OF_WEEK) - 1;
        if (w < 0)
            w = 0;

        return weekDays[w];
    }

    /**
     * 计算两个日期相差多少天
     *
     * @param startTime 时间1：
     * @param endTime   时间2
     * @param format    时间格式： 如yyyy-MM-dd HH:mm:ss
     * @return java.util.Hashtable key： 天、时、分、秒
     */
    public static HashMap<String, Long> getDateDiff(String startTime, String endTime, String format) {
        // 按照传入的格式生成一个simpledateformate对象
        SimpleDateFormat sd = new SimpleDateFormat(format);
        long nd = 1000 * 24 * 60 * 60;// 一天的毫秒数
        long nh = 1000 * 60 * 60;// 一小时的毫秒数
        long nm = 1000 * 60;// 一分钟的毫秒数
        long ns = 1000;// 一秒钟的毫秒数
        long diff;
        HashMap<String, Long> ht = new HashMap<String, Long>();
        try {
            // 获得两个时间的毫秒时间差异
            diff = sd.parse(endTime).getTime() - sd.parse(startTime).getTime();
            long day = diff / nd;// 计算差多少天
            long hour = diff % nd / nh;// 计算差多少小时
            long min = diff % nd % nh / nm;// 计算差多少分钟
            long sec = diff % nd % nh % nm / ns;// 计算差多少秒
            // 输出结果
            ht.put("day", day);
            ht.put("hour", hour);
            ht.put("min", min);
            ht.put("sec", sec);
        } catch (ParseException e) {
            logger.error(getErrorInfo(e));
        }
        return ht;
    }

    /**
     * 计算两个时间相差多少秒
     *
     * @param startTime 起始时间
     * @param endTime   结束时间
     * @param format    时间格式： 如yyyy-MM-dd HH:mm:ss
     * @return
     */
    public static long getCountSec(String startTime, String endTime, String format) {
        HashMap<String, Long> ht = getDateDiff(startTime, endTime, format);
        long day = ht.get("day") * 24 * 60 * 60;
        long hour = ht.get("hour") * 60 * 60;
        long min = ht.get("min") * 60;
        long sec = ht.get("sec");
        return day + hour + min + sec;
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

    /**
     * 把多条json拼接成一条
     *
     * @param strs json字符串数组
     * @return
     */
    public static String togetherJson(String[] strs) {
        String json = "";
        for (int i = 0; i < strs.length; i++) {
            if (i != 0)
                strs[i] = strs[i].replace("{", "");
            if (i != strs.length - 1)
                strs[i] = strs[i].replace("}", ",");
            json += strs[i];
        }
        return json;
    }

    /**
     * 去除字符串中的空格、回车、换行符、制表符
     *
     * @param str
     * @return
     */
    public static String replaceBlank(String str) {
        String dest = "";
        if (str != null) {
            Pattern p = Pattern.compile("\\s*|\t|\r|\n");
            Matcher m = p.matcher(str);
            dest = m.replaceAll("");
        }
        return dest;
    }

    /**
     * Timestamp 转 String
     *
     * @param o
     * @return
     */
    public static String toString(Object o) {

        if (o instanceof Timestamp) {
            return TimestampToString((Timestamp) o);
        }

        return o.toString();
    }

    public static String TimestampToString(Timestamp ts) {

        String tsStr = "";
        DateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        try {
            // 方法一
            tsStr = sdf.format(ts);
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return tsStr;
    }


    public static byte[] int2bytes(byte[] src, int value, int offset) {
        byte[] a = new byte[4];
        a[3] = (byte) ((value >> 24) & 0xff);
        a[2] = (byte) ((value >> 16) & 0xff);
        a[1] = (byte) ((value >> 8) & 0xff);
        a[0] = (byte) ((value) & 0xff);
        for (int i = 0; i < 4; i++) {
            src[offset + i] = a[i];
        }
        return src;
    }

    public static byte[] int2bytes(int value) {
        byte[] a = new byte[4];
        a[3] = (byte) ((value >> 24) & 0xff);
        a[2] = (byte) ((value >> 16) & 0xff);
        a[1] = (byte) ((value >> 8) & 0xff);
        a[0] = (byte) ((value) & 0xff);
        return a;
    }

    public static byte[] byteMerger(byte[] byte_1, byte[] byte_2) {
        byte[] byte_3 = new byte[byte_1.length + byte_2.length];
        System.arraycopy(byte_1, 0, byte_3, 0, byte_1.length);
        System.arraycopy(byte_2, 0, byte_3, byte_1.length, byte_2.length);
        return byte_3;
    }

    public static int ROR4(int signed, int shift) {
        // long unsigned = Integer.toUnsignedLong(signed);
        long unsigned = (long) signed & 0x0FFFFFFFFL;
        long right = unsigned >> shift;
        long left = unsigned << (32 - shift);
        long temp = left | right;
        return (int) temp;
    }

    /**
     * 获取xml标签内容
     *
     * @param context
     * @param tag
     * @return
     */
    public static String getContextByTag(String context, String tag) {
        String result = "";
        int start = context.indexOf("<" + tag + ">") + ("<" + tag + ">").length();
        int end = context.indexOf("</" + tag + ">");
        if (start != -1 && end != -1)
            result = context.substring(start, end);
        //System.out.println(tag + ":\t" + result);
        return result;
    }



    /**
     * ip转int
     *
     * @param ip
     * @return
     */
    public static Long ip2int(String ip) {
        Long num = 0L;
        if (ip == null) {
            return num;
        }

        try {
            ip = ip.replaceAll("[^0-9\\.]", ""); //去除字符串前的空字符
            String[] ips = ip.split("\\.");
            if (ips.length == 4) {
                num = Long.parseLong(ips[0], 10) * 256L * 256L * 256L + Long.parseLong(ips[1], 10) * 256L * 256L + Long.parseLong(ips[2], 10) * 256L + Long.parseLong(ips[3], 10);
                num = num >>> 0;
            }
        } catch (NullPointerException e) {
            logger.error(getErrorInfo(e));
            num = 0L;
        }

        return num;
    }

    /**
     * 获取request信息
     *
     * @param request
     * @return
     */
    @Deprecated
    public static String getRequestInfo(HttpServletRequest request) {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String strBackUrl = "http://" + request.getServerName() // 服务器地址
                + ":" + request.getServerPort() // 端口号
                + httpRequest.getContextPath() // 项目名称
                + httpRequest.getServletPath();// 请求页面或其他地址

        Enumeration paramNames = request.getParameterNames();
        while (paramNames.hasMoreElements()) {
            String paramName = (String) paramNames.nextElement();
            String[] paramValues = request.getParameterValues(paramName);
            if (paramValues.length == 1) {
                String paramValue = paramValues[0];
                if (paramValue.length() != 0) {
                    strBackUrl += "&" + paramName + "=" + paramValue;
                }
            }
        }

        Enumeration headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = (String) headerNames.nextElement();
            String headerValues = request.getHeader(headerName);
            strBackUrl += "&" + headerName + "=" + headerValues;
        }
        return strBackUrl;
    }

    /**
     * @param request
     * @return
     */
    @Deprecated
    public static byte[] getRequestIo(HttpServletRequest request) {
        try {
            ServletInputStream inStream = request.getInputStream();
            ByteArrayOutputStream swapStream = new ByteArrayOutputStream();
            byte[] buff = new byte[8192]; // buff用于存放循环读取的临时数据
            int rc = 0;
            while ((rc = inStream.read(buff, 0, 1024)) > 0) {
                swapStream.write(buff, 0, rc);
            }
            return swapStream.toByteArray(); // in_b为转换之后的结果?
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
            return null;
        }
    }
}
