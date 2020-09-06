package com.zhuling.example.auth.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/5 23:18
 **/
@Data
public class UserInfo implements Serializable {
    private Integer user_id;

    private String user_name;

    private String password;

    private String email;

    private String phone;

    private Integer status;

    private String register_date;
}
