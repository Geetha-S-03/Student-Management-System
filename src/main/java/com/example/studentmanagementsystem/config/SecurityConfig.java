
package com.example.studentmanagementsystem.config;

import com.example.studentmanagementsystem.filter.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        // Disable CSRF
        http.csrf(csrf -> csrf.disable());

        // Disable Basic Authentication
        http.httpBasic(basic -> basic.disable());

        // Stateless Session
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        // Authorization Rules
        http.authorizeHttpRequests(auth -> auth

                .requestMatchers("/register", "/login").permitAll()

                .requestMatchers("/create-admin").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/student", "/student/**")
                .hasAnyRole("USER", "ADMIN")

                .requestMatchers(HttpMethod.POST, "/student", "/student/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT, "/student", "/student/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/student", "/student/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/students")
                .hasRole("ADMIN")

                .anyRequest().authenticated()
        );

        // Custom Error Responses
        http.exceptionHandling(exception -> exception

                // 401 Unauthorized
                .authenticationEntryPoint((request, response, authException) -> {

                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");

                    response.getWriter().write("""
                            {
                                "status": 401,
                                "error": "Unauthorized",
                                "message": "Authentication is required. Please provide a valid JWT token."
                            }
                            """);
                })

                // 403 Forbidden
                .accessDeniedHandler((request, response, accessDeniedException) -> {

                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");

                    response.getWriter().write("""
                            {
                                "status": 403,
                                "error": "Forbidden",
                                "message": "You do not have permission to access this resource."
                            }
                            """);
                })
        );

        // Add JWT Filter
        http.addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }
}
