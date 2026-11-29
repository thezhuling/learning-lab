package com.zhuling.TaoDaXiang.dao;

import com.zhuling.TaoBao.tools.TaoBaoLogicTools;
import com.zhuling.TaoDaXiang.tools.TaoDaXiangLogicTools;
import com.zhuling.TaoDaXiang.tools.TaoDaXiangMethod;
import com.zhuling.service.IExecFinish;
import com.zhuling.thread.JobThread;
import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.selenium.ObjectTools;
import com.zhuling.tools.selenium.SeleniumTools;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-10 01:59
 */
public class TaoDaXiangLoginExecThreadDao extends JobThread {
    private static Logger logger = Logger.getLogger(TaoDaXiangLoginExecThreadDao.class);
    public JSONObject data;
    public IExecFinish execFinish;

    public TaoDaXiangLoginExecThreadDao(JSONObject data) {
        this.data = data;
        this.data.put("info", new JSONArray());
    }

    public void setExecFinish(IExecFinish execFinish) {
        this.execFinish = execFinish;
    }

    @Override
    public void execute() {
        StringBuffer log = new StringBuffer();
        log.append(BasicsTools.getForDate("yyyy-MM-dd HH:mm:ss SSS")).append("\r\n");
        log.append("开始数据同步确认，id为" + this.getKey()).append("\r\n");
        log.append(data).append("\r\n");
        WebDriver driver = null;
        try {
            //初始化一个chrome浏览器实例driver
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.addArguments("user-agent: Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.108 Safari/537.36");
            options.addArguments("Accept=text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8");
            options.addArguments("Accept-Encoding=gzip, deflate, br");
            options.addArguments("Accept-Language=zh-CN,zh;q=0.9,en;q=0.8");
            options.addArguments("cache-control=no-cache");
            options.addArguments("pragma=no-cache");
//            options.addArguments("blink-settings=imagesEnabled=false");
//            options.addArguments("--headless"); //无浏览器模式
            driver = new ChromeDriver(options);
            int typeNum = TaoDaXiangMethod.login(driver, this.data, log);// 登录
            TaoDaXiangLogicTools.setLoginMesaage(typeNum, this.data, log); // 设置登录信息
            boolean getCookieType = true;
            if (typeNum == 5) {
                while (true) {
                    Thread.sleep(BasicsTools.getUuid(0, 60000, new Random()));
                    if (getCookieType) {
                        if (ObjectTools.getCookie(driver, this.data, log)) {
                            getCookieType = false;
                        }
                    }
                    driver.get(TaoDaXiangLogicTools.getTaoDaXiangRandomURL());
                    if (log.length() != 0) {
                        logger.info(log);
                        log = new StringBuffer();
                    }
                }
            }
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
        } finally {
            SeleniumTools.quit_driver(driver, log);
            if (execFinish != null) {
                execFinish.execDone(this.getKey());
                log.append("处理请求结束，id为" + this.getKey()).append("\r\n");
            }
        }
        log.append(BasicsTools.getForDate("yyyy-MM-dd HH:mm:ss SSS"));
        logger.info(log);
    }
}
