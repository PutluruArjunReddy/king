package com.example.kingback.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // Disable CSRF because we use JWT stateless authentication
        http.csrf(csrf -> csrf.disable());

        // Stateless session for JWT
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        // Permission rules
        http.authorizeHttpRequests(auth -> auth

                // Public APIs (no login required)
                .requestMatchers(
                        "/api/auth/login",              // LOGIN API
                        "/api/users/create-admin/**",   // Create Admin
                        "/api/users/create-client/**"   // Create Client
                ).permitAll()

                // Swagger public access
                .requestMatchers(
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs/**"
                ).permitAll()

                // Allow all OPTIONS requests (for frontend)
                .requestMatchers("/**").permitAll()

                // All other APIs require authentication
                .anyRequest().authenticated()
        );

        // Enable basic HTTP auth (for testing only)
        http.httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
