package com.example.BankingSystem.config;

import com.example.BankingSystem.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

       http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/","/h2-console","/h2-console/**").permitAll()
                        .requestMatchers("/","/admin","/customer").permitAll()
                        .requestMatchers("/css/**","/js/**").permitAll()
                        .requestMatchers("/admin/**").permitAll()
                        .requestMatchers("/customer/**").hasRole("CUSTOMER")
                        .anyRequest().authenticated()
                m
                        .formLogin(Customizer.withDefaults())
                        .logout(logout ->logout.permitAll());
                        http.csrf(csrf -> csrf.disable()
                );
                        http.headers(headers -> headers.frameOptions
                                        (frame -> frame.disable()));
//                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}


