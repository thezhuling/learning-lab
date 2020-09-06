package com.zhuling.TaoBao.tools;

import com.zhuling.system.Constant;
import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.dbMethod.DBFactory;
import com.zhuling.tools.selenium.SeleniumTools;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-11-30 00:58
 */
public class TaoBaoLogicTools {
    private static Logger logger = Logger.getLogger(TaoBaoLogicTools.class);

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
     * 获取随机访问地址URL
     *
     * @return String
     */
    public static String getRandomURL() {
        String[] urls = {
                "https://openshop.taobao.com/index.htm",// 千牛
                "https://i.taobao.com/my_taobao.htm?",//我的淘宝
                "https://shoucang.taobao.com/item_collect.htm?",// 收藏夹
                "https://cart.taobao.com/cart.htm?",// 购物车
                "https://helpcenter.taobao.com/index?", // 联系客服
                "https://mpage.taobao.com/hd/download.html?", // 手机逛淘宝
                "https://www.taobao.com/tbhome/page/market-list?", // 商品分类
                "https://www.taobao.com/tbhome/page/sitemap?", // 网址导航
                "https://www.taobao.com/?",//淘宝网首页spm随机
                "https://msg.taobao.com/message/list.htm?" //我的淘宝 消息
        };
        return urls[BasicsTools.getUuid(0, 6, new Random())];
    }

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


    /**
     * 滑动滑动块使用加速度算法（未解决淘宝识别）
     * @param distance
     * @return
     */
    public static List<Integer> get_track(double distance) {
        List<Integer> tracks = new ArrayList();
        //当前位置
        double current = 0;
        double mid = distance * 4 / 5;
        double t = (new Random().nextInt(3) + 1.2);
        double v = 0;
        double a;
        while (current < distance) {
            if (current < mid)
                a = 2;
            else
                a = -3;
            double v0 = v;
            v = v0 + a * t;
            double s = v0 * t + 1 / 2 * a * t * t;
            current += s;
            double result = Math.round(s);
            int print = (int) result;
            if (print != 0) tracks.add(print);
        }
        return tracks;
    }

}
