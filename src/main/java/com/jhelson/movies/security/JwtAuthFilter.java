package com.jhelson.movies.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwt;

    public JwtAuthFilter(JwtService jwt) { this.jwt = jwt; }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String header = req.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                Claims claims = jwt.parse(token).getBody();
                String email = claims.getSubject();
                String role = (String) claims.get("role");

                System.out.println(">>> JWT: subject=" + email + " role=" + role + " path=" + req.getRequestURI());

                var auth = new UsernamePasswordAuthenticationToken(
                        email, null,
                        java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + role))
                );
                System.out.println(">>> GrantedAuthorities=" + auth.getAuthorities());

                org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (Exception e) {
                System.out.println(">>> JWT ERROR: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
        } else {
            System.out.println(">>> No Bearer header for path=" + req.getRequestURI());
        }
        chain.doFilter(req, res);
    }


}
