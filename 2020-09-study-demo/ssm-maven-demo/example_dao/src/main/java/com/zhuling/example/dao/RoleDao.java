package com.zhuling.example.dao;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface RoleDao {
    @Select(" select * " +
            " from example.user as a " +
            " inner join example.user_role as b on a.user_id = b.user_id " +
            " inner join example.role as c on b.role_id = c.role_id where a.user_id = #{user_id}")
    public List<JSONObject> findRoleByUserId(int user_id);
}
