package com.zhuling.example.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zhuling.example.dao.ProductDao;
import com.zhuling.example.service.ProductService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-06-22 18:49
 */

@Service
public class ProductServiceImpl implements ProductService {

    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Autowired
    private ProductDao productDao;

    public List<JSONObject> getProductList(JSONObject param) throws Exception {
        PageHelper.startPage(param.getIntValue("current_page"),param.getIntValue("page_size"));
        return productDao.getProductList();
    }

    @Override
    public void addProduct(JSONObject param) throws Exception {
        productDao.addProduct(param);
    }
}
