package com.zhuling.example.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.zhuling.example.service.OrdersService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-15 04:23
 */
@Controller
@RequestMapping("/orders")
public class OrdersController {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    @Autowired
    private OrdersService ordersService;

    @RequestMapping("/getOrdersList")
    @ResponseBody
    public JSONObject getOrdersList(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            List<JSONObject> list = ordersService.getOrdersList(param);
            if (list.size() > 0) {
                PageInfo pageInfo = new PageInfo(list);
                response.put("code", 1);
                response.put("msg", "success");
                response.put("total_count", pageInfo.getTotal());
                response.put("total_pages", pageInfo.getPages());
                response.put("data", list);
            } else {
                response.put("code", 1);
                response.put("msg", "暂无数据");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

    @RequestMapping("/getOrdersDetails")
    @ResponseBody
    public JSONObject getOrdersDetails(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            int order_id = param.getIntValue("order_id");
            if (order_id != 0) {
                JSONObject ordersDetails = ordersService.getOrdersDetails(order_id);
                if (ordersDetails != null && ordersDetails.size() > 0) {
                    response.put("code", 1);
                    response.put("msg", "success");
                    response.put("data", ordersDetails);
                } else {
                    response.put("code", 0);
                    response.put("msg", "未查询到该订单相关信息");
                }

            } else {
                response.put("code", 0);
                response.put("msg", "error,订单号为空!");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }
}
