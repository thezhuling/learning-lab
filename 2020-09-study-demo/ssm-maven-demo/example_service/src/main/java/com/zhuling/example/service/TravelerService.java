package com.zhuling.example.service;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-16 20:31
 */

public interface TravelerService {

    ArrayList<JSONObject> getTravelers(String traveler_ids) throws Exception;
}
