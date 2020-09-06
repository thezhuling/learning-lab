package com.zhuling.example.auth.provide;

import cn.hutool.core.date.DateUtil;
import com.zhuling.example.auth.model.AccessToken;
import com.zhuling.example.constant.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/20 22:36
 **/
@Component
@Slf4j
public class JwtProvider {
    /**
     * @return java.lang.String
     * @Author Juling
     * @Date 2020/8/17 17:32
     * @Title 从请求中拿到token
     * @method getToken
     * @Param [request]
     **/
    public String getToken(HttpServletRequest request) {
        return request.getHeader(JwtProperties.requestHeader);
    }

    /**
     * @param subject
     * @return java.lang.String
     * @Author 生成token
     * @Date 2020/8/17 17:33
     * @Title
     * @method generateToken
     * @Param [username]
     */
    public AccessToken generateToken(String subject) {
        // 当前时间
        final Date now = new Date();
        // 过期时间
        final Date expirationDate = new Date(now.getTime() + JwtProperties.expirationTime * 1000);
        String token = JwtProperties.tokenPrefix + Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(SignatureAlgorithm.HS512, JwtProperties.apiSecretKey)
                .compact();
        return AccessToken.builder().loginAccount(subject).token(token).expirationTime(expirationDate).build();
    }

    /**
     * 根据用户信息生成token
     */
    public AccessToken generateToken(UserDetails userDetails) {
        return generateToken(userDetails.getUsername());
    }


    /**
     * @return java.lang.String
     * @Author Juling
     * @Date 2020/8/17 17:59
     * @Title 从token中获取主题
     * @method getSubjectFromToken
     * @Param [token]
     **/
    public String getSubjectFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        if (claims != null) {
            return claims.getSubject();
        } else {
            return null;
        }
    }

    /**
     * @return io.jsonwebtoken.Claims
     * @Author Juling
     * @Date 2020/8/17 18:00
     * @Title 从token中拿到负载信息
     * @method getClaimsFromToken
     * @Param [token]
     **/
    private Claims getClaimsFromToken(String token) {
        Claims claims = null;
        try {
            claims = Jwts.parser()
                    .setSigningKey(JwtProperties.apiSecretKey)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            log.error("JWT反解析失败, token已过期或不正确, token : {}", token);
        }
        return claims;
    }

    /**
     * @return boolean
     * @Author Juling
     * @Date 2020/8/17 18:04
     * @Title 验证token是否有效
     * <p>
     * 反解析出token中信息，然后与参数中的信息比较，再校验过期时间
     * <p/>
     * @method validateToken
     * @Param [token, userDetails] token:客户端传入的token userDetails:从数据库中查询出来的用户信息
     **/
    public boolean validateToken(String token, UserDetails userDetails) {
        Claims claims = getClaimsFromToken(token);
        return claims.getSubject().equals(userDetails.getUsername()) && !isTokenExpired(claims);
    }

    /**
     * @return boolean
     * @Author Juling
     * @Date 2020/8/17 18:06
     * @Title 判断token是否已经过期
     * @method isTokenExpired
     * @Param [claims]
     **/
    private boolean isTokenExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }

    /**
     * 刷新token
     * 过滤器会对请求进行验证，所以这里可以不必验证
     *
     * @param oldToken 带tokenHead的token
     */
    public AccessToken refreshToken(String oldToken) {
        String token = oldToken.substring(JwtProperties.tokenPrefix.length());

        // token反解析
        Claims claims = getClaimsFromToken(token);

        //如果token在30分钟之内刚刷新过，返回原token
        if (tokenRefreshJustBefore(claims)) {
            return AccessToken.builder().loginAccount(claims.getSubject()).token(oldToken).expirationTime(claims.getExpiration()).build();
        } else {
            return generateToken(claims.getSubject());
        }
    }

    /**
     * @Author Juling
     * @Date 2020/9/3 01:23
     * @Title 判断token在指定时间内是否刚刚刷新过
     * @method tokenRefreshJustBefore
     * @Param [claims]
     * @return boolean
     **/
    private boolean tokenRefreshJustBefore(Claims claims) {
        Date refreshDate = new Date();
        //刷新时间在创建时间的指定时间内
        if (refreshDate.after(claims.getExpiration()) && refreshDate.before(DateUtil.offsetSecond(claims.getExpiration(), 1800))) {
            return true;
        }
        return false;
    }
}
