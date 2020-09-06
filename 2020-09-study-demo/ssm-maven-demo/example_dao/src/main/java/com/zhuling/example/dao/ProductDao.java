package com.zhuling.example.dao;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-06-22 18:34
 */

@Repository
public interface ProductDao {

    @Select("select * from example.product")
    List<JSONObject> getProductList() throws Exception;

    @Insert("insert into example.product(product_name,product_price,product_desc,product_status,departure_city_name,departure_time) values (" +
            "#{product_name},#{product_price},#{product_desc},#{product_status},#{departure_city_name},#{departure_time})")
    void addProduct(JSONObject param) throws Exception;
}
