package com.muskan.demo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    // Secret key for signing token!
    private final String SECRET = "ek_insan_ki_chuppi_dusre_ko_khokhla_krdeti_hai!";
    private Key getKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // Generate token after login!
    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(
                        System.currentTimeMillis()
                        +1000 * 60 * 60 *24))
                .signWith(getKey())
                .compact();
    }

    // Extract username from token!
    public String extractUsername(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Validate token!
    public boolean validateToken(String token){
        try{
            Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }
}
