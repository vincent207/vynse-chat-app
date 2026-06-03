package com.vynse.chatapp.service;

import com.vynse.chatapp.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
@Slf4j
public class JwtService {

    private final SecretKey secretKey;
    private final long accessTokenExpMs;

    public JwtService(@Value("${app.jwt.secret-key:R4XkM/y4gV8Lp0G13wN2Z9KxV6b8jC5d1aLpI0m7Y9E=}") String secretKey,
                      @Value("${app.jwt.access-token-exp-ms:900000}") long accessTokenExpMs) {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
        this.accessTokenExpMs = accessTokenExpMs;
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(user.getUsername())
                .claim("uid", user.getId())
                .claim("username", user.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenExpMs))
                .signWith(secretKey)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return parseToken(token).get("username", String.class);
    }

    public String extractUserId(String token) {
        return parseToken(token).get("uid", String.class);
    }

    public boolean isValidToken(String token) throws Exception {
        parseToken(token);
        return true;
    }
}
