package com.zhuling.example.mapper;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/4 11:10
 **/
@Mapper
public interface RoleMapper {
    @Select(" select b.role_id,b.role_name,b.role_desc " +
            " from example.user_role as a " +
            " inner join example.role as b " +
            " on a.role_id = b.role_id " +
            " where a.user_id = #{user_id} ")
    public List<JSONObject> findRoleByUserId(int user_id);
}
