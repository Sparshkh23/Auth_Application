package com.app.auth.authenticator_backend.security;

import com.app.auth.authenticator_backend.entities.Role;
import com.app.auth.authenticator_backend.entities.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Getter
@Setter
public class JwtService {

    private final SecretKey key;
    private final long accessTtlSeconds;
    private final long refreshTtlSeconds;
    private final String issuer;

    public JwtService(
            @Value("${security.jwt.secret:dev-secret-change-me-please-do-not-use-in-prod}") String secret,
            @Value("${security.jwt.access-ttl-seconds:3600}") long accessTtlSeconds,
            @Value("${security.jwt.refresh-ttl-seconds:86400}") long refreshTtlSeconds,
            @Value("${security.jwt.issuer:api.substring.com}") String issuer) {

        if (secret == null || secret.length() < 32) {
            // 64 is ideal, but for dev allow shorter with warning - change as needed
            throw new IllegalArgumentException("Invalid secret. Provide a longer secret via security.jwt.secret");
        }

        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTtlSeconds = accessTtlSeconds;
        this.refreshTtlSeconds = refreshTtlSeconds;
        this.issuer = issuer;
    }

    // Generate access token
    public String generateAccessToken(User user) {
        Instant now = Instant.now();

        List<String> roles = user.getRoles() == null
                ? List.of()
                : user.getRoles().stream()
                .map(Role::getName)
                .toList();

        return Jwts.builder()
                .setId(UUID.randomUUID().toString())
                .setSubject(user.getId().toString())
                .setIssuer(issuer)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(accessTtlSeconds)))
                .addClaims(Map.of(
                        "email", user.getEmail(),
                        "roles", roles,
                        "typ", "access"
                ))
                .signWith(key)
                .compact();
    }

    // Generate refresh token
    public String generateRefreshToken(User user, String jti) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setId(jti)
                .setSubject(user.getId().toString())
                .setIssuer(issuer)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(refreshTtlSeconds))) // use refresh TTL
                .claim("typ", "refresh")
                .signWith(key)
                .compact();
    }

    // Parse the token
    public Jws<Claims> parse(String token) {
        try {
            return Jwts.parser().setSigningKey(key).build().parseClaimsJws(token);
        } catch (JwtException e) {
            throw e;
        }
    }

    public boolean isAccessToken(String token) {
        Claims c = parse(token).getBody();
        return "access".equals(c.get("typ"));
    }

    public boolean isRefreshToken(String token) {
        Claims c = parse(token).getBody();
        return "refresh".equals(c.get("typ"));
    }

    // keep old name to avoid breaking callers, but provide a correct alias
    public UUID geUserId(String token) {
        Claims c = parse(token).getBody();
        return UUID.fromString(c.getSubject());
    }

    // clearer name alias
    public UUID getUserId(String token) {
        return geUserId(token);
    }

    public String getJti(String token) {
        return parse(token).getBody().getId();
    }

    @SuppressWarnings("unchecked")
    public List<String> getRoles(String token) {
        Claims c = parse(token).getBody();
        return (List<String>) c.get("roles");
    }

    public String getEmail(String token) {
        Claims c = parse(token).getBody();
        return (String) c.get("email");
    }
}
