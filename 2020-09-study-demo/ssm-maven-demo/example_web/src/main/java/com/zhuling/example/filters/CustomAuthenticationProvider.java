package com.zhuling.example.filters;

import com.zhuling.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.AbstractUserDetailsAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;

/**
 * 取到用户信息之后，真正进行验证的是AuthenticationProvider。
 * 这里同样需要自定义，通过一个取数据库信息的UserDetailsService，
 * 然后进行验证比对。验证失败则生成一个BadCredentialsException，父类会帮我们处理。
 */
@Component("customProvider")
public class CustomAuthenticationProvider extends AbstractUserDetailsAuthenticationProvider {

    @Autowired
    private UserService userService;

    @Override
    protected void additionalAuthenticationChecks(UserDetails userDetails, UsernamePasswordAuthenticationToken authenticationToken) throws AuthenticationException {
        String password = authenticationToken.getCredentials().toString();
        Optional.ofNullable(password).orElseThrow(() -> new BadCredentialsException("密码不能为空"));
        String pwDigest;
        // 对密码加密后验证
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            md5.update(password.getBytes());
            pwDigest = new BigInteger(1, md5.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            throw new BadCredentialsException(e.getMessage());
        }

        // 验证密码
        if (!pwDigest.equals(userDetails.getPassword())) {
            throw new BadCredentialsException("用户名与密码不一致");
        }
    }

    @Override
    protected UserDetails retrieveUser(String username, UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken) throws AuthenticationException {
        return userService.loadUserByUsername(username);
    }
}
