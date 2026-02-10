package com.fitbalance.develop.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ProductionSecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests()
                .antMatchers("/api/**").permitAll()  // APIs públicas
                .antMatchers("/auth/**").permitAll() // Login/registro
                .antMatchers("/weeklyplan/**").permitAll() // Planes alimenticios
                .antMatchers("/daily-meal-logs/**").permitAll() // Registros diarios
                .anyRequest().authenticated()
            .and()
            .httpBasic().disable()  // Desactivar básico
            .formLogin().disable();    // Desactivar formulario por defecto
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.build();
    }
}