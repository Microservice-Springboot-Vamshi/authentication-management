package com.vamshi.authentication_management.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.security.Signature;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtUtil {
    private static final String secret = "vS9k28FhJmP0qWxZ1rA4tYuN7bE6cVdG3pL5oKsM8fQ2zH0xC9";
    private final Key hmackey = new SecretKeySpec(Base64.getDecoder().decode(secret),
            SignatureAlgorithm.HS256.getJcaName());

    public String getToken(String userName, String password, String role){
        Instant now = Instant.now();
        return Jwts.builder()
                .claim("name",userName)
                .claim("role", role)
                .setSubject("jwtToken")
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plus(60L, ChronoUnit.MINUTES)))
                .signWith(hmackey)
                .compact();
    }
}
