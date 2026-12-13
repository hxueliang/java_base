package com.hxl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
public class JWTTest {
    @Test
    public void createToken() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 1);
        claims.put("name", "黄雪凉");

        String token = Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .signWith(SignatureAlgorithm.HS256, "hxl".getBytes())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60))
                .compact();

        System.out.println(token);
    }

    @Test
    public void parseToken() {
        String token =
                "eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoi6buE6Zuq5YeJIiwiaWQiOjEsImV4cCI6MTc5NzA2NjgzMSwiaWF0IjoxNzk3MDY2NzcxfQ.M5ZfAhQ9u_w_ts80O8JCgncrRqkQQ4emhuS98U-9T6o";

        Claims body = Jwts.parser()
                .setSigningKey("hxl".getBytes())
                .parseClaimsJws(token)
                .getBody();

        System.out.println(body);
    }
}
