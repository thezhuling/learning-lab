package com.zhuling.example.dao;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @program: Example
 * @description:
 * @author: Zhuling
 * @create: 2020-07-15 04:17
 */
@Repository
public interface OrdersDao {
    @Select("select a.order_id, a.order_num, a.order_time, a.order_status, b.product_name, b.product_price " +
            "from example.orders as a " +
            "         left join example.product as b on a.product_id = b.product_id " +
            "         left join member as c on a.member_id = c.member_id")
    List<JSONObject> getOrdersList() throws Exception;


    @Select(" " +
            " select a.order_num, " +
            " a.order_time, " +
            " a.people_count, " +
            " a.order_desc, " +
            " a.pay_type, " +
            " a.traveler_ids, " +
            " b.product_name, " +
            " b.departure_city_name, " +
            " b.departure_time, " +
            " b.product_price, " +
            " c.nickname, " +
            " c.member_name, " +
            " c.phone, " +
            " c.email " +
            " from example.orders as a " +
            " inner join example.product as b on a.product_id = b.product_id " +
            " inner join example.member as c on a.member_id = c.member_id where a.order_id = #{order_id} "
    )
    JSONObject getOrdersDetails(int order_id) throws Exception;
}
