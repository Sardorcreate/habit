package com.company.config;

import com.company.util.MD5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

@Component
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {


    private final CustomUserDetailService customUserDetailService;
    private final JWTFilter jwtFilter;

    @Bean
    public AuthenticationProvider authenticationProvider() {
        final DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();

        daoAuthenticationProvider.setUserDetailsService(customUserDetailService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity  http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(AbstractHttpConfigurer::disable);
        http.authorizeHttpRequests(authorizationManagerRequestMatcherRegistry -> authorizationManagerRequestMatcherRegistry.
                requestMatchers("/auth/signup", "/auth/login", "/user").permitAll().
//                    requestMatchers("/auth/signup").hasAnyRole("ADMIN", "SUPERADMIN").
//                    requestMatchers("/update/rsv").hasAnyRole("ADMIN", "SUPERADMIN").
//                    requestMatchers("/read/**").hasAnyRole("ADMIN", "SUPERADMIN").
//                    requestMatchers("/get_user/**").hasAnyRole("ADMIN", "SUPERADMIN").
//                    requestMatchers("/test/***").hasAnyRole("ADMIN", "SUPERADMIN").
                anyRequest().authenticated());

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {

                return rawPassword.toString();
            }

            @Override
            public boolean matches(CharSequence rawPassword,
                                   String encodedPassword) {

                return MD5Util.getMd5(rawPassword.toString()).equals(encodedPassword);
            }
        };
    }
}
