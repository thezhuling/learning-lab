package com.zhuling.example.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.zhuling.example.service.ProductService;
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
 * @create: 2020-06-22 19:11
 */

@Controller
@RequestMapping("/product")
public class ProductController {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    @Autowired
    private ProductService productService;

    /**
     * 获取产品列表
     *
     * @return JSONObject
     */
    @RequestMapping("/getProductList")
    @ResponseBody
    public JSONObject getProductList(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            List<JSONObject> list = productService.getProductList(param);
            if (list.size() > 0) {
                PageInfo pageInfo = new PageInfo(list);
                response.put("code", 1);
                response.put("msg", "success");
                response.put("data", list);
                response.put("total_count", pageInfo.getTotal());
                response.put("total_page", pageInfo.getPages());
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


    @RequestMapping("/addProduct")
    @ResponseBody
    public JSONObject addProduct(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            productService.addProduct(param);
            response.put("code", 1);
            response.put("msg", "success");
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }
}
