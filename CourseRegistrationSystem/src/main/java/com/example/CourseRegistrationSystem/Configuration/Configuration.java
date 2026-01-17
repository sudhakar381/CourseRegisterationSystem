package com.example.CourseRegistrationSystem.Configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@org.springframework.context.annotation.Configuration
@EnableWebSecurity
public class Configuration {
    @Autowired
    UserDetailsService userDetailsService;
    @Bean
    public SecurityFilterChain secure(HttpSecurity http) throws Exception{
       http.csrf(customizer->customizer.disable());
     //   http.formLogin(form -> form.disable());
        http.authorizeHttpRequests(requests-> requests
                .requestMatchers("/admin/**").hasRole("ADMIN")

                .anyRequest().permitAll());
        http.httpBasic(Customizer.withDefaults());
        http.formLogin(Customizer.withDefaults());
        return http.build();
    }

//    @Bean
//    public SecurityFilterChain secure(HttpSecurity http) throws Exception {
//
//        http.csrf(csrf -> csrf.disable());
//
//        http.formLogin(form -> form.disable()); // disable form login
//
//        http.httpBasic(Customizer.withDefaults()); // enable HTTP Basic auth
//
//        http.authorizeHttpRequests(auth -> auth
//                .anyRequest().authenticated()
//        );
//
//        return http.build();
//    }


    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
      //  provider.setUserDetailsService(userDetailsService);   // Correct method
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));

        return provider;
    }


}
