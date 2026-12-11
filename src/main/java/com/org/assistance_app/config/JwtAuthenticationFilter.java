package com.org.assistance_app.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.org.assistance_app.dto.UserDetail;
import com.org.assistance_app.repository.UserRepository;
import com.org.assistance_app.serviceImpl.JwtService;
import com.org.assistance_app.serviceImpl.UserDetailService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor 
@Component  
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private final UserRepository userRepository;

    private final JwtService jwtService;

    private final UserDetailService userDetailService;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //logic to implement validations and other stuff

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.substring(7);

        String username;

        try {
            username = jwtService.extractUsername(token);
            if (username == null || !jwtService.isTokenValid(token, userDetailService.loadUserByUsername(username))) {
                filterChain.doFilter(request, response);
                return;
            }

            var user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
            var authentication = new UsernamePasswordAuthenticationToken(user, null, new UserDetail(user).getAuthorities());

            authentication.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request)
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {
            filterChain.doFilter(request, response);
            e.printStackTrace();
            return;
        }

        filterChain.doFilter(request, response);
    }

}
