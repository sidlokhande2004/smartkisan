package com.smartkisan.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
        http.authorizeHttpRequests(auth->auth
            .requestMatchers("/","/login","/register","/css/**","/js/**","/images/**").permitAll()
            .requestMatchers("/farmer/**").hasRole("FARMER")
            .requestMatchers("/admin/**").hasAnyRole("ADMIN","CENTRE_OPERATOR")
            .anyRequest().authenticated())
        .formLogin(form->form.loginPage("/login").loginProcessingUrl("/login")
            .usernameParameter("email").passwordParameter("password")
            .defaultSuccessUrl("/dashboard",true).failureUrl("/login?error=true").permitAll())
        .logout(logout->logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout=true").permitAll());
        return http.build();
    }
}
