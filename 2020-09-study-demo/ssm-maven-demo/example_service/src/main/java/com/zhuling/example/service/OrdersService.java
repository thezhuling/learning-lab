package com.zhuling.example.service;

import com.alibaba.fastjson.JSONObject;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-15 04:19
 */
public interface OrdersService {
    List<JSONObject> getOrdersList(JSONObject param) throws Exception;

    JSONObject getOrdersDetails(int order_id) throws Exception;
}
