package com.example.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // ✅ REQUIRED
public class SecurityConfig {

   @Bean
   public UserDetailsService userDetailsService(PasswordEncoder encode) {
	   
	   UserDetails user=User.withUsername("wasim").password(encode.encode("wasim")).roles("user").build();
	   
	   UserDetails admin = User.withUsername("admin")
	            .password(encode.encode("admin"))
	            .roles("ADMIN")
	            .build();
	    return new InMemoryUserDetailsManager(user, admin);
   }
   
   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

       http
           .csrf(csrf -> csrf.disable())
           .authorizeHttpRequests(auth -> auth
               .requestMatchers("/products/welcome").permitAll()
               .requestMatchers("/products/**").authenticated()
           )
           .formLogin(Customizer.withDefaults()); // ✅ login page

       return http.build(); // ✅ REQUIRED
   }

   @Bean
   public PasswordEncoder passwordEncoder() {
	   
	   return new BCryptPasswordEncoder();
   }
    
}
