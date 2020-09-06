package com.zhuling.tools.selenium;

import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import net.sf.json.JSONObject;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import sun.misc.BASE64Encoder;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Date;
import java.util.StringTokenizer;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 02:18
 */
public class ObjectTools {


    /**
     * 設置Cookie
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static boolean setCookie(WebDriver driver, JSONObject data, StringBuffer log) {
        try {
            File cookieFile = new File("." + File.separator + "cookie" + File.separator + data.getInt("taobao_account_id") + ".cookie.txt");
            FileReader fileReader = new FileReader(cookieFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(line, ";");

                JavascriptExecutor driver_js_getCookie = (JavascriptExecutor) driver;
                String appName = String.valueOf(driver_js_getCookie.executeScript("return navigator.appName;"));//获取浏览器名称
                if (appName.contains("Internet Explorer")) {
                    String javascript = "" +
                            "function getCookie(name){" +
                            "   var arr,reg=new RegExp(\"(^| )\"+name+\"=([^;]*)(;|$)\");" +
                            "   if(arr=document.cookie.match(reg))" +
                            "       return unescape(arr[2]);" +
                            "   else" +
                            "       return null;" +
                            "}" +
                            "" +
                            "function delCookie(name){" +
                            "   var exp =new Date();" +
                            "   exp.setTime(exp.getTime() - 1);" +
                            "   var cval=getCookie(name);" +
                            "   if(cval!=null)" +
                            "       document.cookie= name +\"=\"+cval+\"; expires=\"+exp.toGMTString();" +
                            "}" +
                            "" +
                            "function setCookie(name,value){" +
                            "   var exp =new Date();" +
                            "   var expireDays=10; " +
                            "   exp.setTime(exp.getTime() + expireDays*24*60*60*1000);" +
                            "   document.cookie = name +\"=\"+ escape (value) +\";expires=\"+ exp.toGMTString() +\";path=/;\"" +
                            "}";
                    driver_js_getCookie.executeScript(javascript);
                }
                while (stringTokenizer.hasMoreTokens()) {
                    String name = stringTokenizer.nextToken();
                    String value = stringTokenizer.nextToken();
                    String domain = stringTokenizer.nextToken();
                    String path = stringTokenizer.nextToken();
                    Date expiry = null;
                    String dt;
                    if (!(dt = stringTokenizer.nextToken()).equals("null")) {
                        //expiry = DateFormat.getDateTimeInstance().parse(dt); //windows操作系统
                        expiry = BasicsTools.cstDataFormatToDate(dt); // Mac系统自定义

                    }
                    boolean isSecure = new Boolean(stringTokenizer.nextToken()).booleanValue();

                    if (appName.contains("Internet Explorer")) {
                        driver_js_getCookie.executeScript("delCookie('" + name + "');");
                        driver_js_getCookie.executeScript("setCookie('" + name + "','" + value + "');");

                    } else {
                        Cookie cookie = new Cookie(name, value, domain, path, expiry, isSecure);
                        driver.manage().addCookie(cookie);
                    }
                }
            }
            return true;
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r");
            return false;
        }
    }

    /**
     * 保存登录后的Cookie
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static boolean getCookie(WebDriver driver, JSONObject data, StringBuffer log) {
        try {
            File cookieFile = new File("." + File.separator + "cookie" + File.separator + data.getInt("taobao_account_id") + ".cookie.txt");
            cookieFile.delete();
            cookieFile.createNewFile();
            FileWriter fileWriter = new FileWriter(cookieFile);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            JavascriptExecutor driver_js_getCookie = (JavascriptExecutor) driver;
            String appName = String.valueOf(driver_js_getCookie.executeScript("return navigator.appName;"));//获取浏览器名称
            if (appName.contains("Internet Explorer")) {

                String cookie = String.valueOf(driver_js_getCookie.executeScript("return document.cookie;"));//通过javascript设置cookie
                String[] cookies = cookie.split(";");
                for (String temp : cookies) {
                    String[] item = temp.split("=");
                    bufferedWriter.write((item[0] + ";" + item[1] + ";" + "10.134.136.48" + ";" + "/" + ";" + "null" + ";" + "false"));
                    bufferedWriter.newLine();
                }
            } else {
                for (Cookie cookie : driver.manage().getCookies()) {
                    bufferedWriter.write((cookie.getName() + ";" + cookie.getValue() + ";" + cookie.getDomain() + ";" + cookie.getPath() + ";" + cookie.getExpiry() + ";" + cookie.isSecure()));
                    bufferedWriter.newLine();
                }
            }

            bufferedWriter.flush();
            bufferedWriter.close();
            fileWriter.close();
            return true;
        } catch (IOException e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r");
            return false;
        }
    }

    /**
     * 获得html标签内容
     *
     * @param html
     * @param tag
     * @return
     */
    public static String htmlToValue(String html, String tag) {
        String left = "<" + tag + ">";
        String right = "</" + tag + ">";
        return html.substring(html.indexOf(left) + left.length(), html.indexOf(right));
    }

    /**
     * 将图片转换成base64格式进行存储
     *
     * @param file
     * @return
     * @throws IOException
     */
    public static String encodeToString(File file) throws IOException {
        BufferedImage image = ImageIO.read(file);
        String imageString = null;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            ImageIO.write(image, "png", bos);
            byte[] imageBytes = bos.toByteArray();
            BASE64Encoder encoder = new BASE64Encoder();
            imageString = encoder.encode(imageBytes);
            bos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return imageString;
    }
}
