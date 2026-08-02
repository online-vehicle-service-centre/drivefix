package com.drivefix.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
@Slf4j
public class JwtUtils {

    @Value("${jwt.exp.time:86400000}")
    private long expTime;

    @Value("${jwt.secret.key:drivefix_secret_jwt_key_must_be_at_least_32_bytes_long_for_security}")
    private String key;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        secretKey = Keys.hmacShaKeyFor(key.getBytes());
    }

    public String generateJwt(CustomUserDetailsImpl userDetails) {
        Date createdAt = new Date();
        Date expAt = new Date(createdAt.getTime() + expTime);

        return Jwts.builder()
                .subject(userDetails.getEmail())
                .issuedAt(createdAt)
                .expiration(expAt)
                .claims(Map.of(
                        "user_id", userDetails.getUserId(),
                        "user_role", userDetails.getRole().name()
                ))
                .signWith(secretKey)
                .compact();
    }

    public Claims verifyJwt(String jwt) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }
}
