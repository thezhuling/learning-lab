package com.zhuling.TaoBao.tools;

import com.zhuling.TaoBao.exception.OverSwipesRuntimeException;
import com.zhuling.system.Constant;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.selenium.ObjectTools;
import com.zhuling.tools.selenium.SeleniumTools;
import net.sf.json.JSONObject;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 02:25
 */
public class TaoBaoMethod {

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
            driver.get("https://www.taobao.com/");
            // 等待页面加载
            SeleniumTools.load(driver);
            // 点击请登录链接
            SeleniumTools.locateElements(driver, "//*[@id='J_SiteNavLogin']/div[1]/div[1]/a[1]").click();
            // 等待页面加载
            SeleniumTools.load(driver);
            // 等待登录框加载
            TaoBaoLogicTools.loading_element(driver, "//div[@id='J_QRCodeLogin']", log);
            // 点击按用户名密码<a>登录
            SeleniumTools.locateElements(driver, "//*[@id=\"J_QRCodeLogin\"]/div[5]/a[1]").click();
            // 等待加载登录form
            TaoBaoLogicTools.loading_element(driver, "//*[@id=\"J_Form\"]", log);
            // 填写用户名
            SeleniumTools.locateElements(driver, "//*[@id=\"TPL_username_1\"]").sendKeys(data.getString("telephone"));
            // 填写密码
            SeleniumTools.locateElements(driver, "//*[@id=\"TPL_password_1\"]").sendKeys(data.getString("password"));
            // 点击登录按钮
            SeleniumTools.locateElements(driver, "//*[@id=\"J_SubmitStatic\"]").click();
            // 等待页面加载
            SeleniumTools.load(driver);
            // 判断显示用户的a标签是否存
            if (SeleniumTools.waitForElementVisible(driver, "//*[@id=\"J_SiteNavLogin\"]/div[1]/div[2]/a[1]", 2, Constant.INTERVAL_TIME)) {
                // 显示用户昵称是否一致
                if (SeleniumTools.locateElements(driver, "//*[@id=\"J_SiteNavLogin\"]/div[1]/div[2]/a[1]").getText().contains(data.getString("taobao_account_name"))) {
                    data.getJSONArray("info").add("正常");
                    return 5; // 登录正常
                }
            } else {
                // 判断错误提示框是否存在
                if (SeleniumTools.waitForElementVisible(driver, "//*[@id=\"J_Message\"]/p", 2, Constant.INTERVAL_TIME)) {
                    // 判断错误信息是否为用户名和密码不匹配
                    if (SeleniumTools.locateElements(driver, "//*[@id='J_Message']/p").getText().contains("你输入的密码和账户名不匹配，是否")) {
                        data.getJSONArray("info").add("用户名或密码错误!");
                        return 2; // 用户名或密码不正确
                    } else {
                        data.getJSONArray("info").add("登录异常,原因待分析!");
                    }
                } else {
                    data.getJSONArray("info").add("登录异常,原因待分析");
                }
            }
        } catch (
                Exception e) {
            data.getJSONArray("info").add("账号登录异常");
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
        }
        return 3; // 失败 异常
    }

    /**
     * 淘宝获取cookie自动登录
     *
     * @param driver
     * @param data
     * @param log
     * @return
     */
    public static boolean taoBaoAutoLoginByCookie(WebDriver driver, JSONObject data, StringBuffer log) {
        try {
            driver.get("https://www.taobao.com/");
            if (ObjectTools.setCookie(driver, data, log)) {
                // 等待页面加载
                SeleniumTools.load(driver);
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
    public static boolean getGoodsInfoByKeyWord(WebDriver driver, JSONObject data, JSONObject items, StringBuffer log) {
        // 判断关键字搜索框是否存在页面中
        try {
            if (SeleniumTools.isLocateElement(driver, "//*[@id=\"q\"]")) {
                // 填写输入关键字
                SeleniumTools.locateElements(driver, "//*[@id=\"q\"]").sendKeys(data.getString("key_words_text"));
                // 点击搜索按钮
                SeleniumTools.locateElements(driver, "//*[@id=\"J_TSearchForm\"]/div[1]/button").click();
                // 等待页面加载
                SeleniumTools.load(driver);
                // 移动滑动块
                moveSlander(driver, data);
                // 等待销量按钮被加载至DOM
                SeleniumTools.waitForElementVisible(driver, "//*[@id=\"J_relative\"]/div[1]/div/ul/li[2]", 2, Constant.INTERVAL_TIME);
                //点击按销量按钮排序
                SeleniumTools.locateElements(driver, "//*[@id=\"J_relative\"]/div[1]/div/ul/li[2]").click();
                // 等待页面加载
                SeleniumTools.load(driver);
                //等待商品列表加载完毕
                TaoBaoLogicTools.loading_element(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div", log);
                // 等待商品列表中的第一列商品被加载
                SeleniumTools.waitForElementVisible(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]", 2, Constant.INTERVAL_TIME);
                String items_price = SeleniumTools.locateElements(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]/div[2]/div[1]/div[1]/strong").getText();
                String items_sales = SeleniumTools.locateElements(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]/div[2]/div[1]/div[2]").getText();
                String items_name = SeleniumTools.locateElements(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]/div[2]/div[2]/a").getText();
                String items_shop_name = SeleniumTools.locateElements(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]/div[2]/div[3]/div[1]/a/span[2]").getText();
                String items_shop_address = SeleniumTools.locateElements(driver, "//*[@id=\"mainsrp-itemlist\"]/div/div/div[1]/div[1]/div[2]/div[3]/div[2]").getText();
                if (!"".equals(items_price)) items.put("items_price", items_price);
                if (!"".equals(items_sales)) items.put("items_sales", items_sales);
                if (!"".equals(items_name)) items.put("items_name", items_name);
                if (!"".equals(items_shop_name)) items.put("items_shop_name", items_shop_name);
                if (!"".equals(items_shop_address)) items.put("items_shop_address", items_shop_address);
                data.getJSONArray("info").add("搜索关键字操作成功");
                return true;
            } else {
                data.getJSONArray("info").add("页面中未找到搜索框");
            }
        } catch (OverSwipesRuntimeException e) {
            data.getJSONArray("info").add(e.getMessage());
            log.append(e.getMessage());
        } catch (Exception e2) {
            data.getJSONArray("info").add("搜索关键词操作异常!");
            log.append(ExceptionTools.getErrorInfo(e2)).append("/r/n");
        }
        return false;
    }

    /**
     * 移动滑动块
     *
     * @param driver
     * @return
     */
    public static void moveSlander(WebDriver driver, JSONObject data) {
        try {
            if (!SeleniumTools.waitForElementVisible(driver, "//*[@id=\"err\"]", 2, Constant.INTERVAL_TIME)) return;
            OUT:
            for (int i = 0; i < 10; i++) {
                if (SeleniumTools.waitForElementVisible(driver, "//*[@id=\"err\"]", 2, Constant.INTERVAL_TIME)) {
                    try {
                        WebElement slider_element = SeleniumTools.locateElements(driver, "//*[@id=\"nc_1_n1z\"]");
                        Actions actions = new Actions(driver);
                        actions.clickAndHold(slider_element).perform();
                        Thread.sleep(new Random().nextInt(200) + 100);

                      /*  actions.moveByOffset(62, 0).perform();
                        Thread.sleep(new Random().nextInt(200) + 150);

                        actions.moveByOffset(144, 0).perform();
                        Thread.sleep(new Random().nextInt(200) + 150);

                        actions.moveByOffset(52, 0).perform();
                        actions.release(slider_element).perform();
                        Thread.sleep(new Random().nextInt(200) + 200);*/
                        // 卡住在淘宝反爬滑动块验证 通过率1% 假以时日解决
                        List<Integer> tracks = TaoBaoLogicTools.get_track(260);
                        for (int track : tracks) {
                            actions.moveByOffset(track, 0).perform();
                        }
                        actions.pause(300);
                        actions.release(slider_element).perform();
                    } catch (StaleElementReferenceException e) {
                    }

                    SeleniumTools.load(driver);
                    if (SeleniumTools.isLocateElement(driver, "//*[@id=\"nocaptcha\"]") &&
                            SeleniumTools.locateElements(driver, "//*[@id=\"nocaptcha\"]/div/span/a").getText().contains("刷新")) {
                        SeleniumTools.locateElements(driver, "//*[@id=\"nocaptcha\"]/div/span/a").click();
                        SeleniumTools.load(driver);
                        Thread.sleep(500 + (i * 10));
                        if (i == 9) throw new OverSwipesRuntimeException("该任务已尝试" + (i + 1) + "次滑动解锁，无法通过！");
                        continue;
                    } else {
                        // 填写输入关键字
                        SeleniumTools.locateElements(driver, "//*[@id=\"q\"]").sendKeys(data.getString("key_words_text"));
                        // 点击搜索按钮
                        SeleniumTools.locateElements(driver, "//*[@id=\"J_TSearchForm\"]/div[1]/button").click();
                        // 等待页面加载
                        SeleniumTools.load(driver);

                        if (SeleniumTools.waitForElementVisible(driver, "//*[@id=\"err\"]", 2, Constant.INTERVAL_TIME))
                            moveSlander(driver, data);
                        else
                            break OUT;
                    }
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
