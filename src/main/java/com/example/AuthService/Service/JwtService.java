//package com.example.AuthService.Service;
//
//
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.function.Function;
//
//@Service
//public class JwtService {
//
//    @Value("${jwt.expiry}") private int expiry;    // seconds
//    @Value("${jwt.secret}") private String secret;
//
//    private SecretKey key() {
//        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//    }
//
//    public String generateToken(String email, String role) {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("role", role);
//        Date now = new Date();
//        Date exp = new Date(now.getTime() + expiry * 1000L);
//
//        return Jwts.builder()
//                .claims(claims)
//                .subject(email)
//                .issuedAt(now)
//                .expiration(exp)
//                .signWith(key())
//                .compact();
//    }
//
//    public Claims extractAllClaims(String token) {
//        return Jwts.parser()
//                .verifyWith(key())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    public String extractEmail(String token) { return extractClaim(token, Claims::getSubject); }
//    public String extractRole(String token)  { return (String) extractAllClaims(token).get("role"); }
//    public Date extractExpiration(String token) { return extractClaim(token, Claims::getExpiration); }
//
//    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
//        return resolver.apply(extractAllClaims(token));
//    }
//
//    public boolean isTokenValid(String token, String email) {
//        return extractEmail(token).equals(email) && extractExpiration(token).after(new Date());
//    }
//}
