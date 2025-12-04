package com.example.tendermanagementapi.tendermanagementapi.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Component
@NoArgsConstructor
public class JwtUtility {

    @Value("${secret}")
    private String secret;
    @Value("${expirationInMillies}")
    private long expirationInMilies;

    private Key getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username){
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationInMilies);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();

    }

    public Claims extractAllClaims(String token){
        try {
            return Jwts.parser()
                    .verifyWith((SecretKey) getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }catch(JwtException e){
            throw new RuntimeException("Invalid Token");
        }
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);

    }

    public boolean isTokenExpired(String token){
        Date expiryDate = extractClaim(token, Claims::getExpiration);
        return expiryDate.before(new Date());
    }

    public boolean validateToken(String token, String username){
        String user = extractUsername(token);

        return username.equals(user) && !isTokenExpired(token);

    }

    public String doGenerateToken(Map<String, Object> claims, String subject){
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationInMilies);

        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith((SecretKey) getSigningKey())
                .compact();


    }





}
