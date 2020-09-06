package com.zhuling.tools.selenium;

import com.zhuling.tools.ExceptionTools;
import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class SeleniumTools {
    private static Logger logger = Logger.getLogger(SeleniumTools.class);

    /**
     * 关闭浏览器
     *
     * @param driver
     */
    public static void quitIe(WebDriver driver, boolean isRestoreDefault) {
        try {
            try {
                if (isRestoreDefault)
                    driver.switchTo().defaultContent();
                JavascriptExecutor driver_js = (JavascriptExecutor) driver;
                driver_js.executeScript("window.onbeforeunload=null;");
            } catch (Exception e) {
            }

            Iterator<String> it = driver.getWindowHandles().iterator();
            while (it.hasNext()) {
                SeleniumTools.switchWindowId(driver, it.next()).close();
            }
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
        }
    }

    /**
     * 反向关闭浏览器
     *
     * @param driver
     */
    public static void reverseQuitIe(WebDriver driver) {
        try {
            ArrayList<String> al = new ArrayList();
            Iterator<String> it = driver.getWindowHandles().iterator();
            while (it.hasNext()) {
                al.add(it.next());
            }

            for (int i = al.size(); i > 0; i--) {
                SeleniumTools.switchWindowId(driver, al.get(i - 1)).close();
            }

        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
        }
    }

    // 通过注入jQuery
    public static void installjQuery(WebDriver driver) {
        JavascriptExecutor driver_js = (JavascriptExecutor) driver;
        driver_js.executeScript(" var headID = "
                + "document.getElementsByTagName(\"head\")[0];"
                + "var newScript = document.createElement('script');"
                + "newScript.type = 'text/javascript';" + "newScript.src = "
                + "'http://code.jquery.com/jquery-2.1.4.min.js';"
                + "headID.appendChild(newScript);");
    }


    public static void load(WebDriver driver) {
        try {
            JavascriptExecutor driver_js = (JavascriptExecutor) driver;
            int startReadyStateNum = 0;
            boolean currentReadyState = false;
            for (int i = 0; i <= 40; i++) {
                String tempReadyState;
                if (currentReadyState) tempReadyState = "complete";
                else tempReadyState = "loading";

                try {
                    tempReadyState = (String) driver_js.executeScript("return document.readyState");
                } catch (Exception e) {
                }

                if (!currentReadyState && "complete".equals(tempReadyState)) {
                    startReadyStateNum++;
                    if (startReadyStateNum == 20) break;
                }
                if (!currentReadyState && !"complete".equals(tempReadyState)) currentReadyState = true;

                if (currentReadyState && "complete".equals(tempReadyState)) break;

                Thread.sleep(20);
            }
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
        }
    }

    /**
     * 页面元素截图
     *
     * @param element org.openqa.selenium.WebElement
     * @return java.io.File
     * @throws Exception
     */
    public static File captureElement(WebDriver driver, WebElement element) throws Exception {
        // Get entire page screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        BufferedImage fullImg = ImageIO.read(screenshot);
        // Get the location of element on the page
        Point point = element.getLocation();
        // Get width and height of the element
        int eleWidth = element.getSize().getWidth();
        int eleHeight = element.getSize().getHeight();
        // Crop the entire page screenshot to get only element screenshot
        BufferedImage eleScreenshot = fullImg.getSubimage(point.getX(), point.getY(), eleWidth, eleHeight);
        ImageIO.write(eleScreenshot, "png", screenshot);
        return screenshot;
    }

    /**
     * 定位元素
     *
     * @param driver          org.openqa.selenium.WebDriver
     * @param xpathExpression xpath表达式
     * @return org.openqa.selenium.WebElement
     */
    public static WebElement locateElements(WebDriver driver, String xpathExpression) {
        return driver.findElement(By.xpath(xpathExpression));
    }

    /**
     * 定位元素
     *
     * @param driver          org.openqa.selenium.WebDriver
     * @param className 类型
     * @return org.openqa.selenium.WebElement
     */
    public static WebElement locateElementsByClass(WebDriver driver, String className) {
        return driver.findElement(By.className(className));
    }

    /**
     * 定位元素
     *
     * @param webElement      org.openqa.selenium.WebElement
     * @param xpathExpression xpath表达式
     * @return org.openqa.selenium.WebElement
     */
    public static WebElement locateElements(WebElement webElement, String xpathExpression) {
        return webElement.findElement(By.xpath(xpathExpression));
    }

    /**
     * 定位元素(集合)
     *
     * @param driver          org.openqa.selenium.WebDriver
     * @param xpathExpression xpath表达式
     * @return List<WebElement>
     */
    public static List<WebElement> locateElementsList(WebDriver driver, String xpathExpression) {
        return driver.findElements(By.xpath(xpathExpression));
    }

    /**
     * 定位元素(集合)
     *
     * @param webElement      org.openqa.selenium.WebElement
     * @param xpathExpression xpath表达式
     * @return List<WebElement>
     */
    public static List<WebElement> locateElementsList(WebElement webElement, String xpathExpression) {
        return webElement.findElements(By.xpath(xpathExpression));
    }

    /**
     * 根据windowId标签切换窗口
     *
     * @param driver   org.openqa.selenium.WebDriver
     * @param windowId 浏览器id
     * @return
     */
    public static WebDriver switchWindowId(WebDriver driver, String windowId) {
        try {
            //Thread.sleep(200);
            return driver.switchTo().window(windowId);
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
            return null;
        }
    }

    /**
     * 根据html<title>标签切换窗口
     *
     * @param driver     org.openqa.selenium.WebDriver
     * @param titleArray 页面标题
     * @return
     */
    public static boolean switchWindowToTitle(WebDriver driver, String[] titleArray) {
        try {
            Set<String> allWindowsId = driver.getWindowHandles();
            // 获取所有的打开窗口的句柄
            for (String windowId : allWindowsId) {
                for (String title : titleArray) {
                    if (switchWindowId(driver, windowId).getTitle().contains(title)) {
                        switchWindowId(driver, windowId);
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
            return false;
        }
    }

    /**
     * 判断元素是否存才
     *
     * @param driver          org.openqa.selenium.WebDriver
     * @param xpathExpression xpath表达式
     * @return boolean
     */
    public static boolean isLocateElement(WebDriver driver, String xpathExpression) {
        boolean status = true;
        try {
            locateElements(driver, xpathExpression);
        } catch (Exception e) {
            status = false;
        }
        return status;
    }

    /**
     * 操作下拉框——值
     *
     * @param driver
     * @param driver_js
     * @param xpathExpression
     * @param selectValue
     * @throws Exception
     */
    public static void setSelectToValue(WebDriver driver, JavascriptExecutor driver_js, String xpathExpression, String selectValue) throws Exception {
        //new Select(webelment).selectByValue(selectValue);
        driver_js.executeScript(
                "for (var i = 0; i < arguments[0].options.length; i++){ " +
                        "if (arguments[0].options[i].value == '" + selectValue + "'){ " +
                        "arguments[0].options[i].selected = true; " +
                        "break; " +
                        "} " +
                        "} ",
                SeleniumTools.locateElements(driver, xpathExpression));
    }

    /**
     * 操作下拉框——内容
     *
     * @param webelment   操作的元素
     * @param selectValue 需要选中的值
     */
    public static void setSelectToVisibleText(WebElement webelment, String selectValue) throws Exception {
        new Select(webelment).selectByVisibleText(selectValue);
    }

    /**
     * 操作下拉框——内容
     *
     * @param webelment   操作的元素
     * @param selectValue 需要选中的值
     */
    public static void setSelectToValue(WebElement webelment, String selectValue) throws Exception {
        new Select(webelment).selectByValue(selectValue);
    }


    /**
     * 获取alert信息并关闭alert
     *
     * @param driver  org.openqa.selenium.WebDriver
     * @param operate 操作：true点击确认，false点击取消
     * @return String
     */
    public static String operateElementsAlert(WebDriver driver, boolean operate) {
        String alertInfo = "";
        try {
            Alert alert = driver.switchTo().alert();  //使用driver.switchTo().alert()方法获取到alert对象
            alertInfo = alert.getText();
            if (operate)
                alert.accept(); //点击确定
            else
                alert.dismiss();//点击取消
        } catch (Exception e) {
            return alertInfo;
        }
        return alertInfo;
    }

    public static String getAlertInfo(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();  //使用driver.switchTo().alert()方法获取到alert对象
            return alert.getText();
        } catch (Exception e) {
            //logger.info(ExceptionTools.getErrorInfo(e));
            return "";
        }
    }

    /**
     * 切换到最新开的窗口 —— 逻辑：指定毫秒获取一次当前全部窗口id，在和传入的上级窗口进行对比。在找到最新的窗口
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param timeOutInSeconds 指定等秒数
     * @param sleepInMillis    指定毫秒数检测
     * @param parentWindowId   父级窗口id
     * @param parentWindowsNum 打开新窗口前的窗口数量
     * @return
     */
    public static boolean switchWindowToLast(WebDriver driver, long timeOutInSeconds, long sleepInMillis, String parentWindowId, int parentWindowsNum) {
        try {
            if (waitForWindowOpen(driver, parentWindowsNum + 1, timeOutInSeconds, sleepInMillis)) {
                //排除当前窗口的句柄，则剩下是新窗口
                Iterator<String> it = driver.getWindowHandles().iterator();
                while (it.hasNext()) {
                    if (parentWindowId == it.next()) continue;
                    switchWindowId(driver, it.next());
                    //WebDriver temp = switchWindowId(driver, it.next());
                    //System.out.println(temp.getCurrentUrl());
                    //System.out.println("=======" + temp.getTitle());
                }
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
            return false;
        }
    }

    /**
     * 切换到最新开的窗口 —— 逻辑：指定毫秒获取一次当前全部窗口id，在url的前缀对比。在找到最新的窗口
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param timeOutInSeconds 指定等秒数
     * @param sleepInMillis    指定毫秒数检测
     * @param prefix           url的前缀
     * @param parentWindowsNum 打开新窗口前的窗口数量
     * @return
     */
    public static boolean switchWindowToPrefix(WebDriver driver, long timeOutInSeconds, long sleepInMillis, String prefix, int parentWindowsNum) {
        try {
            if (waitForWindowOpen(driver, parentWindowsNum + 1, timeOutInSeconds, sleepInMillis)) {
                Iterator<String> it = driver.getWindowHandles().iterator();
                while (it.hasNext()) {
                    WebDriver temp = switchWindowId(driver, it.next());
                    if (temp.getCurrentUrl().contains(prefix)) {
                        return true;
                    }
                }
                return false;
            } else {
                return false;
            }
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
            return false;
        }
    }

    /**
     * alert是否在指定时间出现在
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param timeOutInSeconds 多少秒超时
     * @param sleepInMillis    多少毫秒扫描一次
     * @return boolean
     */
    public static boolean waitForElementsAlert(WebDriver driver, long timeOutInSeconds, long sleepInMillis) {
        try {
            new WebDriverWait(driver, timeOutInSeconds, sleepInMillis).until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断元素是否在指定时间内存在。
     * 只要元素出现在dom结构中（不管属性是显示还是隐藏） 马上返回true
     * 在指定时间仍不存在与dom结构则返回false。
     * 适用于ajax
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param xpathExpression  xpath表达式
     * @param timeOutInSeconds 指定等秒数
     * @param sleepInMillis    指定毫秒数检测
     * @return 出现返回true 否则返回false
     */
    public static boolean waitForElementPresence(WebDriver driver, String xpathExpression, long timeOutInSeconds, long sleepInMillis) {
        try {
            new WebDriverWait(driver, timeOutInSeconds, sleepInMillis).until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpathExpression)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断元素在指定时间是否显示
     * 元素是否在指定时间内显示（存在dom结构且属性为显示）马上返回true
     * 如果到指定时间仍未显示（不存在与dom结构 或者存在于dom结构但属性为‘隐藏’）则返回false
     * 适用于ajax
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param xpathExpression  xpath表达式
     * @param timeOutInSeconds 指定等秒数
     * @param sleepInMillis    指定毫秒数检测
     * @return 出现返回true 否则返回false
     */
    public static boolean waitForElementVisible(WebDriver driver, String xpathExpression, long timeOutInSeconds, long sleepInMillis) {
        try {
            //Thread.sleep(100);
            new WebDriverWait(driver, timeOutInSeconds, sleepInMillis).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathExpression)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断元素是否在指定时间内隐藏或者消失
     * 如果元素消失(不存在于dom结构 或者属性为 ‘隐藏’)则立刻返回true
     * 如果指定时间后元素仍然存在（存在于dom结构且属性为‘显示’）则返回false
     *
     * @param driver           org.openqa.selenium.WebDriver
     * @param xpathExpression  xpath表达式
     * @param timeOutInSeconds 指定等秒数
     * @param sleepInMillis    指定毫秒数检测
     * @return 出现返回true 否则返回false
     */
    public static boolean waitForElementInvisible(WebDriver driver, String xpathExpression, long timeOutInSeconds, long sleepInMillis) {
        try {
            new WebDriverWait(driver, timeOutInSeconds, sleepInMillis).until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpathExpression)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public static boolean waitForWindowOpen(WebDriver driver, int expectedNumberOfWindows, long timeOutInSeconds, long sleepInMillis) {
        try {
            new WebDriverWait(driver, timeOutInSeconds, sleepInMillis).until(ExpectedConditions.numberOfWindowsToBe(expectedNumberOfWindows));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean waitForPageLoad(WebDriver driver) {
        JavascriptExecutor driver_js_waitForPageLoad = (JavascriptExecutor) driver;
        int i = 0;
        while (true) {
            try {
                if (String.valueOf(driver_js_waitForPageLoad.executeScript("return document.readyState")).equals("complete")) {
                    return true;
                } else {
                    if (i < 50) {
                        return false;
                    }
                    Thread.sleep(100);
                    i++;
                    //System.out.print(".");
                }
            } catch (Exception e) {
                return false;
            }
        }
    }

    /**
     * @Description: 操作CheckBox
     * @Param: driver、driver_js、state、xpathExpression
     * @return: void
     * @Author: Zhuling
     * @Date: 2018/12/28
     */
    public static void setCheckBoxSelect(WebDriver driver, JavascriptExecutor driver_js, boolean state, String xpathExpression) {
        WebElement tempElements = SeleniumTools.locateElements(driver, xpathExpression);
        Boolean checked = (Boolean) driver_js.executeScript("return arguments[0].checked", tempElements);
        if (state != checked) {
            driver_js.executeScript("arguments[0].click()", tempElements);
        }
    }

    /**
     * 关闭WebDriver
     *
     * @param driver
     * @param log
     */
    public static void quit_driver(WebDriver driver, StringBuffer log) {
        try {
            if (driver != null) driver.quit();
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e));
        }
    }

}
