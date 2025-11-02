// src/main/java/com/ecoville/config/WebSecurityConfig.java
package com.ecoville.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(request -> {
                    var c = new org.springframework.web.cors.CorsConfiguration();
                    c.addAllowedOrigin("http://localhost:5173");
                    c.addAllowedHeader("*");
                    c.addAllowedMethod("*");
                    c.setAllowCredentials(true);
                    return c;
                }))
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // RESIDENCIAL
                        .requestMatchers("/api/login", "/api/usuarios").permitAll()
                        .requestMatchers("/api/coletas", "/api/coletas/minhas", "/api/coletas/minhas/**").permitAll()
                        // COLETOR
                        .requestMatchers("/api/coletas/disponiveis", "/api/coletas/**").permitAll()
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}