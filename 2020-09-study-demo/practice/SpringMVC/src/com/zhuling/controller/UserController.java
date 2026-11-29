package com.zhuling.controller;

import com.zhuling.po.User;
import com.zhuling.po.UserCustom;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: SpringMVC
 * @description:
 * @author: Zhuling
 * @create: 2019-11-21 19:00
 */
@Controller
@RequestMapping("user")
public class UserController {
    @RequestMapping(value = "hello.do", method = {RequestMethod.POST, RequestMethod.GET})
    public String hello() {
        return "/index";
    }

    @RequestMapping("parameterInt")
    public String parameterInt(int user_id) {
        System.out.println(user_id);
        return "/success";
    }

    @RequestMapping("parameterString")
    public String parameterString(String username) {
        System.out.println(username);
        return "/success";
    }

    @RequestMapping("parameterArray")
    public String parameterArray(Integer[] ids) {
        for (Integer id : ids) {
            System.out.println(id);
        }
        return "/success";
    }

    @RequestMapping("parameterUser")
    public String parameterUser(User user) {
        System.out.println(user);
        return "/success";
    }

    @RequestMapping("parameterUserCustom")
    public String parameterUser(UserCustom userCustom) {
        System.out.println(userCustom);
        return "/success";
    }

    @RequestMapping("userList")
    public String userList(Model model) {
        List<User> list = new ArrayList<>();
        User user1 = new User();
        user1.setUser_id(1);
        user1.setUsername("张三丰");
        user1.setPassword("1234");
        user1.setAddress("北京");

        User user2 = new User();
        user2.setUser_id(2);
        user2.setUsername("李四");
        user2.setPassword("6666");
        user2.setAddress("上海");


        User user3 = new User();
        user3.setUser_id(3);
        user3.setUsername("王五");
        user3.setPassword("88888");
        user3.setAddress("广州");
        list.add(user1);
        list.add(user2);
        list.add(user3);
        model.addAttribute("list", list);
        return "/list";
    }

    @RequestMapping("updateUserById/{user_id}")
    public String updateUserById(@PathVariable Integer user_id) {
        System.out.println(user_id);
        return "/success";
    }

    @RequestMapping("forward")
    public String forward() {
        return "forward:/items/itemsList.do";
    }


    @RequestMapping("queryUser")
    public @ResponseBody
    String queryUser() {
        return "{\"code\":0,\"message\":\"hello world\"}";
    }

    @RequestMapping("listAllUser")
    public @ResponseBody
    List<User> listAllUser() {
        List<User> list = new ArrayList<>();

        User user = new User();
        user.setUser_id(1);
        user.setUsername("张三");

        User user2 = new User();
        user2.setUser_id(2);
        user2.setUsername("李四");

        User user3 = new User();
        user3.setUser_id(3);
        user3.setUsername("王五");

        list.add(user);
        list.add(user2);
        list.add(user3);

        return list;
    }

    @RequestMapping(value = "addUser", method = RequestMethod.POST)
    @ResponseBody
    public User addUser(@RequestBody User user) {
        System.out.println(user);
        return user;
    }

    @RequestMapping("testJSONView")
    @ResponseBody
    public User testJSONView() {
        User user = new User();
        user.setUser_id(1);
        user.setUsername("张德帅");
        user.setPassword("1234");
        user.setAddress("北京市朝阳区");
        return user;
    }
}
