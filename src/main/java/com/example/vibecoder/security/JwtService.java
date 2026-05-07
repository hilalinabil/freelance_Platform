package com.example.vibecoder.security;

import com.example.vibecoder.entities.actions.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // MUST be at least 32 characters for HS256
    private final Key key = Keys.hmacShaKeyFor(
            "your-very-strong-secret-key-should-be-at-least-32-chars".getBytes()
    );

    // 🔐 Generate token
    public String generateToken(User user) {

        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRole().name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 day
                .signWith(key) // ✅ FIXED
                .compact();
    }

    // Extract all claims
    public Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    //  Extract email
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    //Validate token
    public boolean isValid(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}