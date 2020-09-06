package com.zhuling.TaoDaXiang.tools;

import com.zhuling.TaoDaXiang.dao.TaoDaXiangLoginExecThreadDao;
import com.zhuling.system.Constant;
import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.dbMethod.DBFactory;
import com.zhuling.tools.selenium.SeleniumTools;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-17 04:33
 */
public class TaoDaXiangLogicTools {

    private static Logger logger = Logger.getLogger(TaoDaXiangLogicTools.class);

    /**
     * 设置登录信息
     *
     * @param typeNum
     * @param data
     * @param log
     */
    public static void setLoginMesaage(int typeNum, JSONObject data, StringBuffer log) {
        try {
            String sql = " insert into " + Constant.DB_WRITE_LIKN_NAME + ".taobao_account_login(taobao_account_id, taobao_account_login_type, taobao_account_login_desc, " +
                    " updateDate, inputDate) " +
                    " values ('" + data.getInt("taobao_account_id") + "', '" + typeNum + "', '" + data.getJSONArray("info") + "', now(), now()) " +
                    " on duplicate key update taobao_account_login_type = '" + typeNum + "', " +
                    " taobao_account_login_desc = '" + data.getJSONArray("info") + "', " +
                    " updateDate = now(), " +
                    " execute_num = execute_num + 1";
            DBFactory.pool_write().upDate(sql);
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e));
        }
    }

    /**
     * 获取随机访问地址URL
     *
     * @return String
     */
    public static String getTaoDaXiangRandomURL() {
        String[] urls = {
                "https://taodaxiang.com/",// 淘大象首页
                "https://taodaxiang.com/score/index/init",// 动态评分
                "https://taodaxiang.com/shelf/index/init",// 查下架
                "https://taodaxiang.com/credit2",// 旺旺信用查询
                "https://taodaxiang.com/top20w", // top20W词表
                "https://taodaxiang.com/top20w/view/20190826", // 在线查看Top20W词表
                "https://taodaxiang.com/fscreen", // 卡首屏二维码
                "https://taodaxiang.com/category", // 淘宝类目查询
                "https://taodaxiang.com/weight",// 隐形降权查询
                "https://taodaxiang.com/score" // 动态评分计算器
        };
        return urls[BasicsTools.getUuid(0, 6, new Random())];
    }

    /**
     * loading等待
     *
     * @param driver
     * @param log
     * @return
     */
    public static boolean loading_element(WebDriver driver, String xpath, StringBuffer log) {
        try {
            if (SeleniumTools.waitForElementVisible(driver, xpath, 1, Constant.INTERVAL_TIME)) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
            return false;
        }
    }

    /**
     * 将抓取的Items信息录入数据库
     *
     * @param data
     * @param items
     * @param log
     */
    public static void insertItems(JSONObject data, JSONObject items, StringBuffer log) {
        try {
            if (!items.isEmpty()) {
                items.put("key_words_id", data.getInt("key_words_id"));
                if (DBFactory.pool_write().insertJson(Constant.DB_WRITE_LIKN_NAME + ".items", items))
                    data.getJSONArray("info").add("Insert Items success!");
                else
                    data.getJSONArray("info").add("Insert Items failure!");
            }
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e)).append("\r\n");
            data.getJSONArray("info").add("Insert Items Exception!");
        }
    }

    /**
     * 设置关键词任务信息（执行次数、执行状态、执行信息,修改时间）
     *
     * @param key_words_task_id
     * @param info
     * @param log
     */
    public static void setKeyWordsTaskState(int key_words_task_id, JSONArray info, StringBuffer log) {
        try {
            DBFactory.pool_write().upDate("update " + Constant.DB_WRITE_LIKN_NAME + ".key_words_task SET execute_num=execute_num+1,execute_state='1',execute_info='" + info + "',updateDate=now() WHERE key_words_task_id = '" + key_words_task_id + "'");
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e));
        }
    }

    /**
     * 设置关键词信息(是否被搜索，修改时间)
     *
     * @param key_words_id
     * @param log
     */
    public static void setKeyWordsState(int key_words_id, StringBuffer log) {
        try {
            DBFactory.pool_write().upDate("update " + Constant.DB_WRITE_LIKN_NAME + ".key_words set search_state = 1,updateDate = now() where key_words_id = '" + key_words_id + "'");
        } catch (Exception e) {
            log.append(ExceptionTools.getErrorInfo(e));
        }
    }
}
