package com.zhuling.system;

import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-11-30 01:01
 */
public class Constant {

    public static Random random = new Random();
    public static int THREAD_MAX = 70;

    public static int RETRY_NUM = 30;

    public static int OFFER_MAX = 25;

    public static String COOKIES_FILE_PATH = "C:\\TaobaoAutomation\\TaobaoAutomationTool\\cookies";

    public static String DB_MYSQL_DRIVER = "com.mysql.jdbc.Driver";

    public static String DB_WRITE_LIKN_NAME = "zhuling";
    public static String DB_READ_LIKN_NAME = "zhuling";

    public static int INTERVAL_TIME = 20;
}
