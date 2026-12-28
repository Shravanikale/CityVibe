package com.cityvibe.config;

import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import com.cityvibe.repository.UserRepository;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UserRepository users) {
        return email -> users.findByEmail(email)
                .map(u -> User.withUsername(u.getEmail())
                        .password(u.getPasswordHash())
                        .roles(u.getRole().name())
                        .disabled(!u.isActive())
                        .build())
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
    }

    @Bean
    AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(c -> c.disable())

                .authorizeHttpRequests(a -> a

                        // Swagger & error endpoints
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/error"
                        ).permitAll()

                        // Authentication APIs (register, login, logout, etc.)
                        .requestMatchers("/api/auth/**").permitAll()

                        // TEMPORARY FOR TESTING: allow cities & transports without ADMIN role
                        .requestMatchers(
                                "/api/cities/**",
                                "/api/transports/**"
                        ).permitAll()

                        // Public GET APIs for listings
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/listings/**"
                        ).permitAll()

                        // Organizer/Admin-only listing modification APIs
                        .requestMatchers("/api/listings/**").hasAnyRole("ORGANIZER", "ADMIN")

                        // Remaining APIs
                        .anyRequest().authenticated()
                )

                .exceptionHandling(e -> e.authenticationEntryPoint(
                        new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                ))

                .logout(l -> l
                        .logoutUrl("/api/auth/logout")
                        .logoutSuccessHandler(
                                (req, res, auth) -> res.setStatus(204)
                        )
                )

                .build();
    }
}