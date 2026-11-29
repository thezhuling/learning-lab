package com.zhuling.example.auth.model;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

/**
 * @Project Example
 * @Author Juling
 * @Description AccessToken
 * @Date 2020/8/17 17:50
 **/
@Data
@Builder
public class AccessToken {
    private String loginAccount;
    private String token;
    private Date expirationTime;
}
