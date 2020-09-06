package com.zhuling.example.config;

import com.zhuling.example.auth.component.MyAccessDeniedHandler;
import com.zhuling.example.auth.component.MyAuthenticationEntryPoint;
import com.zhuling.example.auth.component.MyAuthenticationFailureHandler;
import com.zhuling.example.auth.component.MyAuthenticationSuccessHandler;
import com.zhuling.example.auth.filter.JWTAuthenticationFilter;
import com.zhuling.example.auth.filter.LoginFilter;
import com.zhuling.example.auth.provide.CustomAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * @Project Example
 * @Author Juling
 * @Description Security配置
 * @Date 2020/8/3 14:15
 **/
@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true,securedEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public AuthenticationProvider authenticationProvider() {
        return new CustomAuthenticationProvider();
    }

    @Bean
    public JWTAuthenticationFilter jwtAuthenticationFilter() {
        return new JWTAuthenticationFilter();
    }

    @Bean
    public MyAuthenticationSuccessHandler myAuthenticationSuccessHandler() {
        return new MyAuthenticationSuccessHandler();
    }

    @Bean
    public MyAuthenticationFailureHandler myAuthenticationFailureHandler() {
        return new MyAuthenticationFailureHandler();
    }

    @Bean
    public MyAuthenticationEntryPoint myAuthenticationEntryPoint() {
        return new MyAuthenticationEntryPoint();
    }

    @Bean
    public MyAccessDeniedHandler myAccessDeniedHandler() {
        return new MyAccessDeniedHandler();
    }

    /**
     * @return com.zhuling.example.auth.filter.LoginFilter
     * @Author Juling
     * @Date 2020/8/4 23:46
     * @Title 创建继承UsernamePasswordAuthenticationFilter的自定义LoginFilter
     * @method loginFilter
     * @Param []
     **/
    @Bean
    LoginFilter loginFilter() throws Exception {
        LoginFilter loginFilter = new LoginFilter();
        loginFilter.setAuthenticationSuccessHandler(myAuthenticationSuccessHandler());
        loginFilter.setAuthenticationFailureHandler(myAuthenticationFailureHandler());
        loginFilter.setAuthenticationManager(authenticationManagerBean());
        loginFilter.setFilterProcessesUrl("/login");
        loginFilter.setUsernameParameter("username");
        loginFilter.setPasswordParameter("password");
        return loginFilter;
    }


    /**
     * @return org.springframework.security.access.hierarchicalroles.RoleHierarchy
     * @Author Juling
     * @Date 2020/8/3 20:39
     * @Title 配置继承关系
     * @method roleHierarchy
     * @Param []
     **/

    @Bean
    RoleHierarchy roleHierarchy() {
        RoleHierarchyImpl hierarchy = new RoleHierarchyImpl();
        hierarchy.setHierarchy("ROLE_ADMIN > ROLE_USER");
        return hierarchy;
    }


    /**
     * @return org.springframework.security.crypto.password.PasswordEncoder
     * @Author 配置加密
     * @Date 2020/8/3 15:21
     * @Title
     * @method passwordEncoder
     * @Param []
     **/
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
                .antMatchers("/admin/**").hasRole("ADMIN")
                .antMatchers("/user/**").hasRole("USER")
                // 其他请求都需要认证后才能访问
                .anyRequest().authenticated()
                .and()
                .cors()
                .and()
                .csrf().disable()
                // 关闭Session机制
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                // 添加未登录与权限不足异常处理器
                .exceptionHandling()
                .accessDeniedHandler(myAccessDeniedHandler())
                .authenticationEntryPoint(myAuthenticationEntryPoint())
                .and()
                .addFilterBefore(loginFilter(), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.authenticationProvider(authenticationProvider());
    }

}
