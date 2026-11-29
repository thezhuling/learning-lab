package com.zhuling.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @program: SpringMVC
 * @description:
 * @author: Zhuling
 * @create: 2019-11-22 01:09
 */
@Controller
@RequestMapping("items")
public class Items {
    @RequestMapping("itemsList")
    public String itemsList() {
        System.out.println("跨类转发成功");
        return "/success";
    }
}
