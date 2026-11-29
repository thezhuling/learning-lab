package com.zhuling.mapper.user;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.user.bean.User;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-11-23 20:24
 */
@Repository("userDao")
public interface UserDao {
    List<JSONObject> userList(JSONObject page_parameter);

    int removeUserById(int user_id);

    int insertUser(User user);

    JSONObject findUser(String telephone);
}
