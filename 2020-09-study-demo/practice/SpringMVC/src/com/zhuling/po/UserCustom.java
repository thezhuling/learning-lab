package com.zhuling.po;

import java.util.List;
import java.util.Map;

/**
 * @program: SpringMVC
 * @description:
 * @author: Zhuling
 * @create: 2019-11-21 20:42
 */
public class UserCustom {
    private User user;
    private List<User> list;
    private Map<String, Object> map;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<User> getList() {
        return list;
    }

    public void setList(List<User> list) {
        this.list = list;
    }

    public Map<String, Object> getMap() {
        return map;
    }

    public void setMap(Map<String, Object> map) {
        this.map = map;
    }

    @Override
    public String toString() {
        return "UserCustom{" +
                "user=" + user +
                ", list=" + list +
                ", map=" + map +
                '}';
    }
}
