package com.zhuling.example.auth.provide;

import com.zhuling.example.auth.service.imp.CustomUserDetailsService;
import lombok.SneakyThrows;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.AbstractUserDetailsAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;

import javax.annotation.Resource;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/4 11:24
 **/
public class CustomAuthenticationProvider extends AbstractUserDetailsAuthenticationProvider {
    @Resource
    private CustomUserDetailsService customUserDetailsService;

    @SneakyThrows(NoSuchAlgorithmException.class)
    @Override
    protected void additionalAuthenticationChecks(UserDetails userDetails, UsernamePasswordAuthenticationToken authenticationToken) throws AuthenticationException {
        String password = authenticationToken.getCredentials().toString();
        Optional.ofNullable(password).orElseThrow(() -> new BadCredentialsException("密码不能为空"));
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        md5.update(password.getBytes());
        String pwDigest = new BigInteger(1, md5.digest()).toString(16);
        // 验证密码
        if (!pwDigest.equals(userDetails.getPassword())) {
            throw new BadCredentialsException("用户名或密码不一致");
        }
    }

    @Override
    protected UserDetails retrieveUser(String username, UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken) throws AuthenticationException {
        return customUserDetailsService.loadUserByUsername(username);
    }
}
