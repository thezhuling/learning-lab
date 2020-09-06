package com.zhuling.example.dao;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-16 20:23
 */

@Repository
public interface TravelerDao {
    @Select(" select " +
            " traveler_id," +
            " traveler_name," +
            " traveler_sex," +
            " traveler_phone," +
            " traveler_type," +
            " certificate_type," +
            " certificate_num " +
            " from traveler " +
            " where find_in_set(traveler_id,#{traveler_ids})")
    ArrayList<JSONObject> getTravelers(String traveler_ids) throws Exception;
}
