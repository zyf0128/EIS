package com.zhuyin.app.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.zhuyin.app.entity.Graduate;
import com.zhuyin.app.entity.User;

import java.util.Date;

/**
 * @author zhuyin
 */
public class TokenUtil {

    /**
     * token令牌过期时间，单位毫秒
     */
    private static final long EXPIRE = 1000 * 60 * 60 * 24 * 7;

    /**
     * token令牌秘钥
     */
    private static final String SECRET_KEY = "my-secret";
    /**
     * token令牌发行者
     */
    private static final String ISSUER = "zhuyin";

    /**
     * token令牌主题
     */
    private static final String SUBJECT = "login auth";

    public static String build(User user) {
        return JWT.create()
                .withClaim("userId", user.getUserId())
                .withClaim("username", user.getUsername())
                .withClaim("avatar",user.getAvatar())
                .withSubject(SUBJECT)
                .withIssuer(ISSUER)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRE))
                .sign(Algorithm.HMAC256(SECRET_KEY));
    }

    /**
     * 验证 token 是否正确
     * @param token 客户端传来的 token
     */
    public static DecodedJWT verify(String token) {
        try {
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(SECRET_KEY)).build();
            return jwtVerifier.verify(token);
        } catch (JWTVerificationException e) {
            throw new RuntimeException("token验证失败...");
        }
    }
}