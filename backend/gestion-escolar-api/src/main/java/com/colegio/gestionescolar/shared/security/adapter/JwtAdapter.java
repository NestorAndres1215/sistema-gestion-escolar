package com.colegio.gestionescolar.shared.security.adapter;

import com.colegio.gestionescolar.shared.security.config.JwtProperties;
import com.colegio.gestionescolar.shared.security.port.TokenProviderPort;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class JwtAdapter implements TokenProviderPort {

    private final JwtProperties properties;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                properties.secret().getBytes(StandardCharsets.UTF_8)
        );
    }

    @Override
    public String generateToken(
            Long userId,
            List<String> roles,
            Long sessionId
    ) {

        Instant now = Instant.now();

        var builder = createTokenBuilder(userId, roles, now);

        if (sessionId != null) {
            builder.claim("sid", sessionId);
        }

        return builder
                .signWith(getSigningKey())
                .compact();
    }

    private JwtBuilder createTokenBuilder(
            Long userId,
            List<String> roles,
            Instant now
    ) {
        return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("id", userId)
                .claim("roles", roles)
                .issuedAt(Date.from(now))
                .expiration(
                        Date.from(now.plusMillis(properties.accessTokenExpiration()))
                );
    }

    @Override
    public String extractUserId(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Long extractSesionId(String token) {
        return extractClaim(token, claims -> claims.get("sid", Long.class));
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    @Override
    public boolean validateToken(String token, String userId) {

        try {
            String extractedUserId = extractUserId(token);

            return extractedUserId.equals(userId)
                    && !isTokenExpired(token);

        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private <T> T extractClaim(
            String token,
            Function<Claims, T> resolver
    ) {

        Claims claims = extractAllClaims(token);

        return resolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    @Override
    public Long extractSessionId(String token) {
        return extractClaim(token, claims -> claims.get("sid", Long.class));
    }
}