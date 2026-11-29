package com.zhuling.example.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.zhuling.example.dao.OrdersDao;
import com.zhuling.example.dao.TravelerDao;
import com.zhuling.example.service.OrdersService;
import com.zhuling.example.service.TravelerService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-15 04:20
 */
@Service
public class OrdersServiceImpl implements OrdersService {

    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Autowired
    private OrdersDao ordersDao;

    @Autowired
    private TravelerService travelerService;

    @Override
    public List<JSONObject> getOrdersList(JSONObject param) throws Exception {
        PageHelper.startPage(param.getIntValue("current_page"),param.getIntValue("page_size"));
        return ordersDao.getOrdersList();
    }

    @Override
    public JSONObject getOrdersDetails(int order_id) throws Exception {
        JSONObject ordersDetails = ordersDao.getOrdersDetails(order_id);
        String traveler_ids = ordersDetails.getString("traveler_ids");
        if (traveler_ids != null) {
            ArrayList<JSONObject> travelers = travelerService.getTravelers(traveler_ids);
            ordersDetails.put("travelers", travelers);
        }
        return ordersDetails;
    }
}
