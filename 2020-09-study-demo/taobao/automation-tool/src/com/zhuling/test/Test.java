package com.zhuling.test;

import com.zhuling.tools.fateadm.Api;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 05:41
 */
public class Test {
    public static void main(String[] args) throws Exception {
        Api api = new Api();
        String app_id = "308480";
        String app_key = "tGOyQJufK4SAHH8Bo4SZAxfalRUg7Dog";
        String pd_id = "108480";
        String pd_key = "vECTCqX+hjRaA+IGgQcj2ShXZt/c19dY";
//            String pred_type = "30400";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
//            String pred_type = "50100";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
        String pred_type = "30400";// 具体类型可以查看官方网站的价格页选择具体的类型，不清楚类型的，可以咨询客服
        api.Init(app_id, app_key, pd_id, pd_key); // 对象生成之后，在任何操作之前，需要先调用初始化接口
        System.out.println(api.QueryBalc());
    }
}
