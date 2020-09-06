package com.zhuling.example.mapper;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select * from example.user")
    List<JSONObject> getUserList() throws Exception;

    @Select("select * from example.user where user.user_name = #{user_name}")
    @Results({
            @Result(column = "user_id", property = "roles", javaType = List.class,
                    many = @Many(select = "com.zhuling.example.mapper.RoleMapper.findRoleByUserId"))
    })
    JSONObject getUserByName(String username);
}
