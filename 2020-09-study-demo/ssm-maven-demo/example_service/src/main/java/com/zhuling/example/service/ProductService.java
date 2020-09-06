package com.zhuling.example.service;

import com.alibaba.fastjson.JSONObject;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-06-22 18:48
 */
public interface ProductService {
    List<JSONObject> getProductList(JSONObject param) throws Exception;

    void addProduct(JSONObject param) throws Exception;
}
