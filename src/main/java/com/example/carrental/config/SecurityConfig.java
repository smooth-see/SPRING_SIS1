package com.example.carrental.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
public class SecurityConfig {

    @Bean
    public JdbcUserDetailsManager users(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        var paths = PathPatternRequestMatcher.withDefaults();

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.DELETE, "/api/cars/{id}").hasRole("ADMIN")
                        .anyRequest().permitAll()
                )
                .csrf(csrf -> csrf.ignoringRequestMatchers(
                        paths.matcher(HttpMethod.POST, "/api/cars"),
                        paths.matcher(HttpMethod.PUT, "/api/cars/{id}")
                ))
                .formLogin(login -> login
                        .loginProcessingUrl("/api/login")
                        .successHandler((request, response, authentication) -> response.setStatus(204))
                        .failureHandler((request, response, exception) -> response.setStatus(401))
                )
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint((request, response, exception) -> response.setStatus(401))
                );

        return http.build();
    }

    @Bean
    @Profile("dev")
    public ApplicationRunner demoUsers(
            JdbcUserDetailsManager users,
            PasswordEncoder encoder,
            @Value("${PRACTICE7_USER_PASSWORD:}") String userPassword,
            @Value("${PRACTICE7_ADMIN_PASSWORD:}") String adminPassword
    ) {
        return args -> {
            createUser(users, encoder, "user", userPassword, "USER");
            createUser(users, encoder, "admin", adminPassword, "ADMIN");
        };
    }

    private void createUser(
            JdbcUserDetailsManager users,
            PasswordEncoder encoder,
            String username,
            String password,
            String role
    ) {
        if (!password.isBlank() && !users.userExists(username)) {
            users.createUser(User.withUsername(username)
                    .password(encoder.encode(password))
                    .roles(role)
                    .build());
        }
    }
}