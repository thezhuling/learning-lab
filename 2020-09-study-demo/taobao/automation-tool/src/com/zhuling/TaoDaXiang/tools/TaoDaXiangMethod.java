package com.zhuling.TaoDaXiang.tools;

import com.zhuling.TaoBao.tools.TaoBaoLogicTools;
import com.zhuling.system.Constant;
import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.selenium.ObjectTools;
import com.zhuling.tools.selenium.SeleniumTools;
import net.sf.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-10 02:02
 */
public class TaoDaXiangMethod {
    /**
     * 登录
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static int login(WebDriver driver, JSONObject data, StringBuffer log) {
        try {
            driver.get("https://taodaxiang.com/");
            // 等待页面加载
            SeleniumTools.load(driver);
            // 点击请登录链接
            SeleniumTools.locateElements(driver, "/html/body/div[1]/div/a[2]").click();
            // 等待页面加载
            SeleniumTools.load(driver);
            // 加载登录form
            if (SeleniumTools.waitForElementVisible(driver, "//form[@id=\"fm1\"]", 2, Constant.INTERVAL_TIME)) {
                // 填写登录邮箱
                SeleniumTools.locateElements(driver, "//input[@id=\"email\"]").sendKeys(data.getString("taobao_account_name"));
                // 填写密码
                SeleniumTools.locateElements(driver, "//input[@id=\"password\"]").sendKeys(data.getString("password"));
                // 页面元素截图
                File file = SeleniumTools.captureElement(driver, SeleniumTools.locateElements(driver, "//img[@id=\"code_img\"]"));
                // 获取识别码
                String resp = BasicsTools.readCode(file);
                SeleniumTools.locateElements(driver, "//input[@id=\"code\"]").sendKeys(resp);
                SeleniumTools.locateElements(driver, "//input[@id=\"btn-login\"]").click();
                SeleniumTools.load(driver);
                // 验证码是否正确
                if (SeleniumTools.waitForElementVisible(driver, "//*[@id=\"msg\"]", 2, Constant.INTERVAL_TIME)) {
                    String message = SeleniumTools.locateElements(driver, "//div[@id=\"msg\"]").getText();
                    if (message.contains("验证码不正确或系统异常")) {
                        data.getJSONArray("info").add("未通过验证码识别");
                        return 1; //  1：打码未通过,再次尝试登录
                    } else if (message.contains("用户不存在或密码错误")) {
                        data.getJSONArray("info").add("用户不存在或密码错误");
                        return 2; //  2：用户名或密码错误
                    } else {
                        data.getJSONArray("info").add(message);
                        return 3; // 输出非成功原因
                    }
                } else {
                    if (SeleniumTools.locateElements(driver, "/html/body/div[1]/div/a[3]/span").getText().contains(data.getString("taobao_account_name"))) {
                        data.getJSONArray("info").add("登录成功!");
                        return 5; // 正常
                    } else {
                        data.getJSONArray("info").add("账号登录异常");
                        return 4; // 原因未知，待排查
                    }
                }
            } else {
                data.getJSONArray("info").add("未加载到登录Form表单");
            }
        } catch (Exception e) {
            data.getJSONArray("info").add("账号登录异常");
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
        }
        return 4; // 失败 异常
    }

    /**
     * 获取淘大象cookie自动登录
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static boolean taoDaXiangAutoLoginByCookie(WebDriver driver, JSONObject data, StringBuffer log) {
        try {
            driver.get("https://taodaxiang.com/");
            if (ObjectTools.setCookie(driver, data, log)) {
                SeleniumTools.load(driver);// 等待页面加载
                return true; // 根据任务类型转发不同的页面
            } else {
                data.getJSONArray("info").add("账号Cookie验证登录失败");
                return false;
            }
        } catch (Exception e) {
            data.getJSONArray("info").add("账号登录异常");
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
        }
        return false;
    }

    /**
     * 根据搜索关键字获取商品数据
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static boolean getItemsByKeyWord(WebDriver driver, JSONObject data, JSONObject items, StringBuffer log) {
        try {
            // 点击手淘app媒体查询类别 //*[@id="rank_form"]/div[1]/div/span/a[3]
            SeleniumTools.locateElements(driver, "//form[@id=\"rank_form\"]/div[1]/div/span/a[3]").click();
            // 点击查询模式为行业 //*[@id="pattern"]/div/span[1]/a[3]
            SeleniumTools.locateElements(driver, "//div[@id=\"pattern\"]/div/span[1]/a[3]").click();
            // 点击排序方式为销量 //*[@id="uc-cpu"]/a[3]
            SeleniumTools.locateElements(driver, "//span[@id=\"uc-cpu\"]/a[3]").click();
            // 输入关键字词 //*[@id="rank_form"]/div[5]/div/input
            SeleniumTools.locateElements(driver, "//form[@id=\"rank_form\"]/div[5]/div/input").sendKeys(data.getString("key_words_text"));
            // 设置起始页为1
            WebElement input_start = SeleniumTools.locateElements(driver, "//input[@id=\"input_start\"]");
            if (!"1".equals(input_start.getText())) {
                input_start.clear();
                input_start.sendKeys("1");
            }

            // 设置终止页为1
            WebElement input_end = SeleniumTools.locateElements(driver, "//input[@id=\"input_end\"]");
            if (!"1".equals(input_end.getText())) {
                input_end.clear();
                input_end.sendKeys("1");
            }
            // 点击查询按钮
            SeleniumTools.locateElements(driver, "//form[@id=\"rank_form\"]/div[8]/input").click();
            // 等待请求响应完毕
            SeleniumTools.load(driver);
            // 如果进度条消失 说明获取数据队列完成
            if (SeleniumTools.waitForElementInvisible(driver, "//div[@id=\"progress\"]", 2, Constant.INTERVAL_TIME)) {
                return taoDaXiangPutItems(driver, data, items, log);
            } else {
                data.getJSONArray("info").add("淘大象服务器异常");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.append(ExceptionTools.getErrorInfo(e));
            data.getJSONArray("info").add("搜索关键字操作异常");
        }
        return false;
    }

    public static boolean taoDaXiangPutItems(WebDriver driver, JSONObject data, JSONObject items, StringBuffer log) {
        try {
            if (SeleniumTools.waitForElementVisible(driver, "//div[@id=\"dialog-rank-panel\"]", 1, Constant.INTERVAL_TIME)) {
                TaoDaXiangLogicTools.loading_element(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]", log);
                String items_name = SeleniumTools.locateElements(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]/td[2]/a").getText();
                String items_price = SeleniumTools.locateElements(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]/td[3]").getText();
                String items_sales = SeleniumTools.locateElements(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]/td[4]").getText();
                String items_shop_name = SeleniumTools.locateElements(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]/td[8]").getText();
                String items_shop_address = SeleniumTools.locateElements(driver, "//div[@id=\"dialog-rank-panel\"]/div[1]/div[2]/table/tbody/tr[1]/td[10]").getText();
                if (!"".equals(items_price)) items.put("items_price", items_price);
                if (!"".equals(items_sales)) items.put("items_sales", items_sales);
                if (!"".equals(items_name)) items.put("items_name", items_name);
                if (!"".equals(items_shop_name)) items.put("items_shop_name", items_shop_name);
                if (!"".equals(items_shop_address)) items.put("items_shop_address", items_shop_address);
                return true;
            } else {
                data.getJSONArray("info").add("数据列表未显示");
            }
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
        }
        return false;
    }
}
