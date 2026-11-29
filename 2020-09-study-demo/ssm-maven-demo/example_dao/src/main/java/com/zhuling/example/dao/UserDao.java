package com.zhuling.example.dao;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Many;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface UserDao {
    @Select("select * from example.user where user.user_name = #{user_name}")
    @Results({
            @Result(column = "user_id", property = "roles", javaType = List.class,
                    many = @Many(select = "com.zhuling.example.dao.RoleDao.findRoleByUserId"))
    })
    public JSONObject findUserByName(String user_name);
}
