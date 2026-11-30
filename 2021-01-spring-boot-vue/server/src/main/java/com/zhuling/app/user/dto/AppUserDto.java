package com.zhuling.app.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * @Description: app_user dto
 * @Author liuzh
 * @Date 2021/1/5 11:14
 * @Version 1.0
 */
@Entity
@Data
@Builder
@Table(name = "app_user")
@NoArgsConstructor
@AllArgsConstructor
public class AppUserDto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appUserId;
    private String appUserName;
    private String appUserPassword;
    private String appUserMobile;
    private String appUserSex;
    private String appUserEmail;
    private String remarks;
    private Date createDate;
    private Date updateDate;
}
