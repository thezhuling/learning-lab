package com.zhuling.example.auth.model;

import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @Project Example
 * @Author Juling
 * @Description UserDetail
 * @Date 2020/8/5 23:16
 **/
@Data
public class UserDetail implements UserDetails, Serializable {
    private static final long serialVersionUID = 1L;

    private UserInfo userInfo;

    private List<RoleInfo> roleInfoList;

    private Collection<? extends GrantedAuthority> grantedAuthorities;

    private List<String> roles;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (grantedAuthorities != null) return this.grantedAuthorities;
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();
        List<String> authorities = new ArrayList<>();
        roleInfoList.forEach(role -> {
            authorities.add(role.getRole_name());
            grantedAuthorities.add(new SimpleGrantedAuthority(role.getRole_name()));
        });
        this.grantedAuthorities = grantedAuthorities;
        this.roles = authorities;
        return this.grantedAuthorities;
    }


    @Override
    public String getPassword() {
        return this.userInfo.getPassword();
    }

    @Override
    public String getUsername() {
        return this.userInfo.getUser_name();
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;     //账户是否未过期
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // 账户是否没被锁定
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // 账户凭据是否没过期
    }

    @Override
    public boolean isEnabled() {
        return this.userInfo.getStatus() != 0; // 账户是否启用
    }

}
