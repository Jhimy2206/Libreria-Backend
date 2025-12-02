package com.books.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final UserDetailsService jwtUserDetailsService;
    private final JwtRequestFilter jwtRequestFilter;

    // AUTENTICADOR PRINCIPAL
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // ENCRIPTACIÓN
    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // INDICAR A SPRING SECURITY TU SERVICIO JWT
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(jwtUserDetailsService).passwordEncoder(passwordEncoder());
    }

    // CONFIGURACIÓN DE RUTAS, JWT Y FILTROS
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(req -> req
                        // RUTAS PÚBLICAS
                        .requestMatchers(antMatcher("/login")).permitAll()
                        .requestMatchers(antMatcher("/usuarios/registrar")).permitAll()

                        // LIBROS — si quieres que puedan listarlos sin login
                        .requestMatchers( antMatcher("/libros/**")).permitAll()

                        // CATEGORÍAS
                        .requestMatchers( antMatcher("/categorias/**")).permitAll()

                        // AUTHORS (si deseas que sean públicas)
                        .requestMatchers(antMatcher("/autores/**")).permitAll()

                        // TODO LO DEMÁS REQUIERE TOKEN
                        .anyRequest().authenticated()
                )

                // desactivar login por formulario
                .formLogin(AbstractHttpConfigurer::disable)

                // manejador de excepciones no autorizadas
                .exceptionHandling(e -> e.authenticationEntryPoint(jwtAuthenticationEntryPoint));

        // REGISTRAR EL FILTRO JWT PARA VALIDAR TOKENS
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}



