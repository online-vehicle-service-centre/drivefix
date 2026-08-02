package com.drivefix.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomJwtVerificationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            String headerValue = request.getHeader("Authorization");
            if (headerValue != null && headerValue.startsWith("Bearer ")) {
                String jwt = headerValue.substring(7);
                Claims claims = jwtUtils.verifyJwt(jwt);

                Long userId = claims.get("user_id", Long.class);
                String userRole = claims.get("user_role", String.class);
                String email = claims.getSubject();

                // Create a temporary principal object (using a Map or nested class in Security is common, we can reuse CustomUserDetailsImpl if preferred, 
                // but let's mimic the Healthcare project which created a JwtDTO. To save files, I'll pass userId as principal string or a simple record)
                // Let's create a local JWT DTO record inside this class to keep it clean.
                JwtDTO dto = new JwtDTO(userId, userRole, email);
                
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        dto, null, List.of(new SimpleGrantedAuthority(userRole)));
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            SecurityContextHolder.clearContext();
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().print("Invalid JWT - Authentication Failed!!!!!");
        }
    }
    
    public record JwtDTO(Long userId, String userRole, String email) {}
}
