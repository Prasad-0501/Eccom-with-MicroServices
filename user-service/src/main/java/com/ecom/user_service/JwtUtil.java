package com.ecom.user_service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.hibernate.annotations.CollectionIdMutability;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

import java.util.Date;

@Component
public class JwtUtil
{
private final SecretKey key;
private final Long jwtExpirationnMs;

    public JwtUtil(@Value("${app.jwt.secret}") String secret, @Value("${app.jwt.expiration-ms}") Long jwtExpirationnMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.jwtExpirationnMs = jwtExpirationnMs;
    }

    public String generate_token(Long userId ,String email,String role ){

        Long now = System.currentTimeMillis();

         return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("email",email)
                .claim("role",role)

                .issuedAt(new Date(now))
                .expiration(new Date(now+jwtExpirationnMs))
                .signWith(key)
                .compact();

    }

    public Jws<Claims> vaildateToken(String token)
    {
     return   Jwts
             .parser()
             .verifyWith(key)
             .build()
             .parseSignedClaims(token);
    }

    public Long getUserIdFromToken(String token){
        Claims claims=vaildateToken(token).getBody();

        return Long.valueOf(claims.getSubject());
    }
}
