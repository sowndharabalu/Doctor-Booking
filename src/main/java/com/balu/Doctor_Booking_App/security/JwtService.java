package com.balu.Doctor_Booking_App.security;

import com.balu.Doctor_Booking_App.enums.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    private final Long expiration;
    private final SecretKey secretKey;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration-ms}") Long expiration) {
        if (secret == null || secret.isBlank())
            throw new IllegalStateException("JWT secret must not be empty");

        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);

        if (keyBytes.length < 32)
            throw new IllegalArgumentException("Secret key length must be at least 32 bytes");

        secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.expiration = expiration;
    }

    public String generateToken(UserDetails details) {

        String role = details.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("");
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + this.expiration);

        return Jwts.builder()
                .subject(details.getUsername())
                .claim("role", role)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(secretKey)
                .compact();
    }

    private Claims extractAllClaims(String token) throws JwtException {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Role extractRole(String token) {
        String role = extractAllClaims(token).get("role", String.class);
        return Role.valueOf(role);
    }

    public boolean isTokenValid(String token, UserDetails details) {
        try {
            var claims = extractAllClaims(token);
            String username = claims.getSubject();
            return username != null && (username.equals(details.getUsername()));
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public Long getExpirationSec() {
        return this.expiration / 1000;
    }

}
