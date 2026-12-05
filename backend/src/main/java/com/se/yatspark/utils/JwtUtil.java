package com.se.yatspark.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final String SECRET = System.getenv("YATSPARK_JWT_SECRET");

    private static Algorithm signingAlgorithm() {
        if (SECRET == null || SECRET.isBlank()) {
            throw new IllegalStateException("Set YATSPARK_JWT_SECRET before using authentication.");
        }
        return Algorithm.HMAC256(SECRET);
    }

    public static String createToken(Map<String, Object> claims) {
        return JWT.create().withClaim("claims", claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .sign(signingAlgorithm());
    }

    public static Map<String, Object> verifyToken(String token) {
        return JWT.require(signingAlgorithm()).build().verify(token).getClaim("claims").asMap();
    }
}
