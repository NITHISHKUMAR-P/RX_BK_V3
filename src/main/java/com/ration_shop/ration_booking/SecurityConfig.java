package com.ration_shop.ration_booking;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // disable CSRF for simplicity
            .cors(cors -> {})             // enable CORS
            .authorizeHttpRequests(auth -> auth
                // ✅ Public endpoints for registration, OTP, login, Swagger
                .requestMatchers(
                    "/api/users/register/**",
                    "/api/users/register",
                    "/api/users/register/step1",
                    "/api/users/register/verify-otp",
                    "/api/users/login",
                    "/api/users/login/verify",
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/api/users/set-password",
                    "/swagger-ui.html"
                ).permitAll()
                // everything else needs authentication
                .anyRequest().authenticated()
            )
            // disable default login forms
            .httpBasic(basic -> basic.disable())
            .formLogin(form -> form.disable());

        return http.build();
    }

    // ✅ CORS filter for frontend
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(List.of("http://localhost:5173")); // frontend origin
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }

    // ✅ Password encoder for storing hashed passwords
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
