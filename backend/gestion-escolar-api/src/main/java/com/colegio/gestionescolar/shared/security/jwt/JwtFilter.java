
package com.colegio.gestionescolar.shared.security.jwt;

import com.colegio.gestionescolar.modules.auth.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.shared.http.port.CookiePort;
import com.colegio.gestionescolar.shared.security.adapter.JwtAdapter;
import com.colegio.gestionescolar.shared.security.port.TokenAuthenticationPort;
import com.colegio.gestionescolar.shared.security.service.AccessTokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final TokenAuthenticationPort authenticationService;
    private final CookiePort cookiePort;
    private final JwtAdapter jwtAdapter;
    private final SessionRepositoryPort sessionRepository;
    private final AccessTokenService accessTokenService;

    @Override
    protected boolean shouldNotFilter(
            @NonNull HttpServletRequest request) {

        String path = request.getServletPath();

        return path.equals("/auth/login")
                || path.equals("/auth/refresh");
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        try {

            if (SecurityContextHolder.getContext().getAuthentication() == null) {

                String token = extractToken(request);

                if (token != null && !token.isBlank()
                        && hasValidClaims(token)) {

                    String userId = jwtAdapter.extractUserId(token);
                    Long sessionId = jwtAdapter.extractSesionId(token);

                    Long userIdValue = Long.valueOf(userId);

                    // Validar que el Access Token sea el último registrado en Redis.
                    if (accessTokenService.isValid(sessionId, token)) {

                        Session session = sessionRepository.findById(sessionId)
                                .orElse(null);

                        if (session != null
                                && isValidSession(session, userIdValue)) {

                            UserDetails userDetails =
                                    authenticationService.authenticate(token);

                            UsernamePasswordAuthenticationToken authentication =
                                    new UsernamePasswordAuthenticationToken(
                                            userDetails,
                                            null,
                                            userDetails.getAuthorities()
                                    );

                            authentication.setDetails(
                                    new WebAuthenticationDetailsSource()
                                            .buildDetails(request)
                            );

                            SecurityContextHolder.getContext()
                                    .setAuthentication(authentication);
                        }
                    }
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }

    private String extractToken(HttpServletRequest request) {

        String authorization = request.getHeader("Authorization");

        if (authorization != null && authorization.startsWith("Bearer ")) {
            return authorization.substring(7).trim();
        }

        Cookie[] cookies = request.getCookies();

        return cookiePort.getValue(cookies, "jwt");
    }

    private boolean hasValidClaims(String token) {

        String userId = jwtAdapter.extractUserId(token);
        Long sessionId = jwtAdapter.extractSesionId(token);

        return userId != null && !userId.isBlank()
                && sessionId != null;
    }

    private boolean isValidSession(Session session, Long userId) {

        return session.getUser().getId().equals(userId)
                && session.getStatus() == StateEnum.ACTIVE
                && session.getExpiresAt().isAfter(LocalDateTime.now())
                && session.getRevokedAt() == null;
    }
}
