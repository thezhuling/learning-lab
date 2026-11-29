package com.zhuling.example.auth.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/5 23:22
 **/
@Data
public class RoleInfo implements Serializable {

    private Integer role_id;

    private String role_name;

    private String role_desc;

    private String register_date;
}
