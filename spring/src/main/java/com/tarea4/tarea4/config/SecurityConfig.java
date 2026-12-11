package com.tarea4.tarea4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig{
    @Bean
    public PasswordEncoder passwordencoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder){
        UserDetails administrador = User.builder()
            .username("cc5002")
            .password(encoder.encode("examen2026-2"))
            .roles("ADMIN")
            .build();

        UserDetails auditor = User.builder()
            .username("auditor")
            .password(encoder.encode("log-auditor"))
            .roles("AUDITOR")
            .build();
        
        return new InMemoryUserDetailsManager(administrador, auditor);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(auth -> auth.requestMatchers(
            "/",
            "/buscador",
            "/api/avistamientos/**",
            "/estadisticas-registros",
            "/js/**",
            "/css/**",
            "/images/**"
            ).permitAll()
            .requestMatchers("/admin-registros", "/admin-registros/**")
            .hasRole("ADMIN")
            .requestMatchers("/mensajes-log", "/mensajes-log/**")
            .hasAnyRole("ADMIN", "AUDITOR")
            .anyRequest().authenticated()
        )
        .formLogin(form -> form.defaultSuccessUrl("/buscador", true).permitAll())
        .logout(logout -> logout.logoutSuccessUrl("/buscador").permitAll());
    return http.build();
    }
}