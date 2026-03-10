package com.especializando.demo.security;

import java.util.Date;
import javax.crypto.SecretKey;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;


public class JwtUtil {

    private static final SecretKey key = Jwts.SIG.HS256.key().build();
    private static final long EXPIRATION_TIME = 3600000; 

    public static String generateToken(String username) {
        return Jwts.builder()
                  .subject(username) 
                  .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                  .signWith(key) 
                  .compact();
    }

   public static String extractUsername(String token) {
        return Jwts.parser()
                   .verifyWith(key)       
                   .build()
                   .parseSignedClaims(token) 
                   .getPayload()            
                   .getSubject();
    }

   public static boolean validateToken(String token) {
        try {
            Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            
            return false;
        }
   } 
}