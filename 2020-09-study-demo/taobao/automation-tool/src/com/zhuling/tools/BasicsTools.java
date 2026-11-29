package com.zhuling.tools;

import com.zhuling.tools.fateadm.Api;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URLEncoder;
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
    private static Logger logger = Logger.getLogger(BasicsTools.class);

    private BasicsTools() {
    }

    public static String readCode(File file) {
        try {
            Api api = new Api();
            String app_id = "319035";
            String app_key = "BtWHE+mygQXz9iKMN78u/p/lpKaTZRdT";
            String pd_id = "119035";
            String pd_key = "l2i2tVlZiDK0Uz0zNPtG5Iha2pKBmRtl";
//            String pred_type = "30400";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
//            String pred_type = "50100";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
            String pred_type = "30400";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
            api.Init(app_id, app_key, pd_id, pd_key); // 对象生成之后，在任何操作之前，需要先调用初始化接口
            return api.PredictExtend(pred_type, encodeToByte(file));  // 返回识别结果的详细信息
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /**
     * 将图片转换成byte[]格式进行存储
     *
     * @param file
     * @return
     * @throws IOException
     */
    public static byte[] encodeToByte(File file) {
        byte[] imageBytes = null;
        try {
            BufferedImage image = ImageIO.read(file);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", bos);
            imageBytes = bos.toByteArray();
            bos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return imageBytes;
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
     * 时间加减
     *
     * @param source  时间
     * @param pattern yyyy-MM-dd HH:mm:ss
     * @param field   Calendar.YEAR、Calendar.MONTH、Calendar.DATE
     * @param amount  数量
     * @return
     */
    public static String timeOperation(String source, String pattern, int field, int amount) {
        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat(pattern);
        Date date = null;
        try {
            date = df.parse(source);//可以是自己定的加减时间，也可以用new Date()系统时间
        } catch (ParseException e) {
            e.printStackTrace();
        }
        c.setTime(date);
        c.add(field, amount);//添加多少个月
        return df.format(c.getTime()); //打印添加或减少之后的时间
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
     * 获取指定日期是星期几
     *
     * @param dt date类型时间
     * @return java.lang.String 1-7 代表星期几
     */
    public static int getWeekOfDate(Date dt) {
        int[] weekDays = {7, 1, 2, 3, 4, 5, 6};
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

    public static String getPramString(JSONObject pramData, boolean encType) {
        Map<String, String> map = new TreeMap<String, String>();

        Iterator<String> sIterator = pramData.keys();
        while (sIterator.hasNext()) {
            // 获得key
            String key = sIterator.next();
            // 根据key获得value, value也可以是JSONObject,JSONArray,使用对应的参数接收即可
            String value = pramData.getString(key);
            map.put(key, value);
        }

        String pramInfoStr = "";
        Set<String> keySet = map.keySet();
        Iterator<String> iter = keySet.iterator();
        while (iter.hasNext()) {
            String key = iter.next();
            String value = "";
            try {
                value = map.get(key);
                if (encType) {
                    value = URLEncoder.encode(value, "UTF-8");
                }
            } catch (UnsupportedEncodingException e) {
                logger.error(getErrorInfo(e));
            }
            pramInfoStr += key + "=" + value + "&";
        }

        if (pramInfoStr.length() != 0) {
            if (pramInfoStr.substring(pramInfoStr.length() - 1, pramInfoStr.length()).equals("&")) {
                pramInfoStr = pramInfoStr.substring(0, pramInfoStr.length() - 1);
            }
        }
        return pramInfoStr;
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
     * 返回手机号码
     */
    public static String getTel() {
        String[] telFirst = "134,135,136,137,138,139,150,151,152,157,158,159,130,131,132,155,156,133,153".split(",");
        int index = getNum(0, telFirst.length - 1);
        String first = telFirst[index];
        String second = String.valueOf(getNum(1, 888) + 10000).substring(1);
        String third = String.valueOf(getNum(1, 9100) + 10000).substring(1);
        return first + second + third;
    }

    /**
     * @param start
     * @param end
     * @return
     */
    public static int getNum(int start, int end) {
        return (int) (Math.random() * (end - start + 1) + start);
    }

    /**
     * 通过身份证号码获取出生日期、性别、年龄
     *
     * @param certificateNo
     * @return 返回的出生日期格式：1990-01-01   性别格式：F-女，M-男
     */
    public static Map<String, String> getBirAgeSex(String certificateNo) {
        String birthday = "";
        String age = "";
        String sexCode = "";

        int year = Calendar.getInstance().get(Calendar.YEAR);
        char[] number = certificateNo.toCharArray();
        boolean flag = true;
        if (number.length == 15) {
            for (int x = 0; x < number.length; x++) {
                if (!flag) return new HashMap();
                flag = Character.isDigit(number[x]);
            }
        } else if (number.length == 18) {
            for (int x = 0; x < number.length - 1; x++) {
                if (!flag) return new HashMap();
                flag = Character.isDigit(number[x]);
            }
        }
        if (flag && certificateNo.length() == 15) {
            birthday = "19" + certificateNo.substring(6, 8) + "-"
                    + certificateNo.substring(8, 10) + "-"
                    + certificateNo.substring(10, 12);
            sexCode = Integer.parseInt(certificateNo.substring(certificateNo.length() - 3, certificateNo.length())) % 2 == 0 ? "F" : "M";
            age = (year - Integer.parseInt("19" + certificateNo.substring(6, 8))) + "";
        } else if (flag && certificateNo.length() == 18) {
            birthday = certificateNo.substring(6, 10) + "-"
                    + certificateNo.substring(10, 12) + "-"
                    + certificateNo.substring(12, 14);
            sexCode = Integer.parseInt(certificateNo.substring(certificateNo.length() - 4, certificateNo.length() - 1)) % 2 == 0 ? "F" : "M";
            age = (year - Integer.parseInt(certificateNo.substring(6, 10))) + "";
        }
        Map<String, String> map = new HashMap();
        map.put("birthday", birthday);
        map.put("age", age);
        map.put("sexCode", sexCode);
        return map;
    }


    /**
     * 计算身份证有效期
     * 16岁以下的，发给有效期为5年的居民身份证；16周岁至25周岁的，发给有效期为10年的居民身份证；26周岁至45周岁的，发给有效期为20年的居民身份证；46周岁以上的，发给长期有效的居民身份证。
     *
     * @param age
     * @return
     */
    public static int getValidNum(int age) {
        if (age < 16) {
            return 5;
        } else if (age >= 16 && age <= 25) {
            return 10;
        } else if (age >= 26 && age <= 45) {
            return 20;
        } else if (age >= 46) {
            return 9999;
        }
        return 0;
    }

    /**
     * 获取指定日期
     * 进行计算（相加或相减）后的日期
     *
     * @param appointDate
     * @param year
     * @param month
     * @param day
     * @return
     */
    public static String getAppointAfterDate(String appointDate, int year, int month, int day) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dataFormatToData(appointDate, "yyyy-MM-dd"));
            if (year != 0) calendar.add(Calendar.YEAR, year);
            if (month != 0) calendar.add(Calendar.MONTH, month);
            if (day != 0) calendar.add(Calendar.DATE, day);
            return getDatetostr(calendar.getTime(), "yyyy-MM-dd");
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return "";
    }

    /**
     * 将CST格式的日期字符串转换为所需要日期格式的字符串
     *
     * @param cst_data CST格式字符串
     * @param pattern  需要转换成的日期格式
     * @return String
     */
    public static String cstDataFormatToString(String cst_data, String pattern) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);
            Date date = sdf.parse(cst_data);
            return new SimpleDateFormat(pattern).format(date);
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return "";
    }

    /**
     * 将CST格式的日期字符串转换Date类型
     *
     * @param cst_data CST格式字符串
     * @return Date
     */
    public static Date cstDataFormatToDate(String cst_data) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);
            return sdf.parse(cst_data);
        } catch (Exception e) {
            logger.error(getErrorInfo(e));
        }
        return null;
    }
}
