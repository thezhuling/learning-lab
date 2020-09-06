package com.zhuling.example.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.dao.TravelerDao;
import com.zhuling.example.service.TravelerService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-16 20:33
 */
@Service
public class TravelerServiceImpl implements TravelerService {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Autowired
    private TravelerDao travelerDao;

    @Override
    public ArrayList<JSONObject> getTravelers(String traveler_ids) throws Exception {
        return travelerDao.getTravelers(traveler_ids);
    }
}
