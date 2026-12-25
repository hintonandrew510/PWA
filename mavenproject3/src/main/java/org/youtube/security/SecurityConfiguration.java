/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

/**
 *
 * @author andrewhinton
 */
@Configuration
@EnableWebSecurity
@Service
public class SecurityConfiguration {

    private final PasswordEncoder passwordEncoder;

    public SecurityConfiguration(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    // [...] 
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth)
            throws Exception {
        auth
                .inMemoryAuthentication()
                .withUser("user").password(passwordEncoder.encode("password")).roles("USER")
                .and()
                .withUser("admin").password(passwordEncoder.encode("admin")).roles("ADMIN");
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                //
                .authorizeHttpRequests(auth -> auth
                // 1. Allow public pages
                // 1. Allow unauthenticated access to H2 console
                .requestMatchers(PathRequest.toH2Console()).permitAll()
                .requestMatchers("/", "/error","/channel", "/h2-console/**", "/contact", "/thankyou", "/public/**").permitAll()
                // 2. Allow static resources so Thymeleaf styling/scripts load for guests
                .requestMatchers("/css/**", "/js/**", "/image/**", "/webjars/**").permitAll()
                // 3. Require login for everything else
                .anyRequest().authenticated()
                )
                // 2. Disable CSRF for H2 console (otherwise login/queries fail with 403)
                .csrf(csrf -> csrf
                .ignoringRequestMatchers(PathRequest.toH2Console())
                )
                // 3. Allow H2 console to render inside HTML <frame> tags
                .headers(headers -> headers
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                )
                .formLogin(form -> form
                .loginPage("/login")
                .permitAll() // Ensure the custom login page itself is public
                )
                .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
                        
                );

        return http.build();
    }
}
