package com.example.travel_booking_backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter  extends OncePerRequestFilter {
    private final CustomUserDetailsService userDetailsService;
    private  final JwtTokenProvider tokenProvider;

    @Value("${jwt.accessKey}")
    protected String ACCESS_KEY;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        try {
            final String authHeader = request.getHeader("Authorization");

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            final String jwt = authHeader.substring(7); // cắt "Bearer "
            final String username = tokenProvider.extractUsername(jwt, ACCESS_KEY);

            // 2️⃣ Nếu username hợp lệ và chưa có authentication trong context
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                if (tokenProvider.isValidToken(jwt, ACCESS_KEY)) {
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);

                    log.debug("✅ JWT hợp lệ, user xác thực: {}", username);
                } else {
                    log.warn("❌ Token không hợp lệ hoặc đã hết hạn cho user: {}", username);
                }
            }
        } catch (Exception e) {
            log.error("Lỗi khi xác thực JWT: {}", e.getMessage());
        }

        // 3️⃣ Cho phép request đi tiếp
        filterChain.doFilter(request, response);
    }
}
