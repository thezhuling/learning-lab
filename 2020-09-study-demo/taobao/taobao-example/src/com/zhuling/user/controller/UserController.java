package com.zhuling.user.controller;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.system.requestlog.annotation.RequestLog;
import com.zhuling.user.bean.User;
import com.zhuling.user.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-11-23 20:33
 */

@Controller("userController")
@RequestMapping("user")
public class UserController {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    @Resource
    private UserService userService;

    @RequestMapping("userList")
    @ResponseBody
    @RequestLog(methods = "userList", module = "UserController")
    public JSONObject userList(@RequestBody JSONObject page_parameter) {
        JSONObject response = new JSONObject();
        response.put("code", 0);
        response.put("msg", "failure");
        List<JSONObject> list = userService.userList(page_parameter);
        if (list.size() > 0) {
            response.put("code", 1);
            response.put("msg", "success");
            response.put("count", list.get(0).getIntValue("num"));
            response.put("data", list);
            return response;
        } else {
            response.put("code", 1);
            response.put("msg", "暂无数据");
        }
        return response;
    }

    @RequestMapping("removeUser")
    @ResponseBody
    @RequestLog(methods = "removeUser", module = "UserController")
    public Map<String, Object> removeUser(@RequestBody int user_id) {
        Map<String, Object> map = new HashMap<>();
        try {
            int march_row = userService.removeUserById(user_id);
            if (march_row > 0) {
                map.put("code", 1);
                map.put("msg", "success");
            } else {
                map.put("code", 0);
                map.put("msg", "failure");
            }
        } catch (Exception e) {
            logger.error(e);
            map.put("code", 1);
            map.put("msg", "系统异常");
        }
        return map;
    }

    @RequestMapping("addUser")
    @ResponseBody
    @RequestLog(methods = "addUser", module = "UserController")
    public Map<String, Object> addUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            int march_row = userService.addUser(user);
            if (march_row > 0) {
                response.put("code", 1);
                response.put("msg", "success");
            } else {
                response.put("code", 0);
                response.put("msg", "failure");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 1);
            response.put("msg", "系统异常");
        }
        return response;
    }

    @RequestMapping("login")
    @RequestLog(module = "userController", methods = "login")
    @ResponseBody
    public JSONObject login(@RequestBody JSONObject user) {
        JSONObject response = new JSONObject();
        try {
            JSONObject result_user = userService.login(user);
            if (result_user != null) {
                if (user.getString("password").equals(result_user.getString("password"))) { // success
                    response.put("code", 1);
                    response.put("msg", "success");
                } else {
                    response.put("code", 0);
                    response.put("msg", "密码不正确!");
                }
            } else {
                response.put("code", 0);
                response.put("msg", "该用户尚未注册!");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常!");
        }
        return response;
    }

}
