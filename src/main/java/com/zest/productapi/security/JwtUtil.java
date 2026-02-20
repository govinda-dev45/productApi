package com.zest.productapi.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {

    private String secret = "mySecretKey123";

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour
                .signWith(SignatureAlgorithm.HS512, secret)
                .compact();
    }
    
    public String extractUsername(String token) {

        return io.jsonwebtoken.Jwts.parser()
                .setSigningKey("mySecretKey123")
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

}
