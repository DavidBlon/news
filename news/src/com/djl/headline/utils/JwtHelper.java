package com.djl.headline.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;

/**
 * JwtHelper
 * 用于生成与解析 JWT 的工具类（非 Maven 环境）
 * 依赖：
 *   - jjwt-api-0.11.x.jar
 *   - jjwt-impl-0.11.x.jar
 *   - jjwt-jackson-0.11.x.jar
 */
import com.alibaba.druid.util.StringUtils;
import io.jsonwebtoken.*;


@SuppressWarnings("all")
public class JwtHelper {

    private static long tokenExpiration = 24 * 60 * 60 * 1000;
    private static String  tokenSignKey = "123456";

    /**
     * 生成token字符串
     */
    public static String createToken(Long userId){
        String token = Jwts.builder()
                .setSubject("YYGH-USER")
                .setExpiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .claim("userId", userId)
                .signWith(SignatureAlgorithm.HS512, tokenSignKey)
                .compressWith(CompressionCodecs.GZIP)
                .compact();
        return token;
    }
    /**
     * 从token字符串获取userID
     */
    public static Long getUserId(String token){
        if (StringUtils.isEmpty(token)){
            return null;
        }
        Jws<Claims> jws = Jwts.parser().setSigningKey(tokenSignKey)
                .parseClaimsJws(token);
        Claims claims = jws.getBody();
        Integer userId = (Integer) claims.get("userId");
        return userId.longValue();
    }
    /**
     * 判断token是否有效
     */
    public static boolean isExpired(String token){
        try {
            boolean isExpire = Jwts.parser()
                    .setSigningKey(tokenSignKey)
                    .parseClaimsJws(token)
                    .getBody()
                    .getExpiration()
                    .before(new Date());
            // 没有过期,有效返回false
            return isExpire;
        } catch (Exception e) {
            return true;
        }
    }
}
