package com.productapp.config;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)  throws Exception{
		//to make authenticate each request we need to add this
		http.
		//to make authenticate each request we need to add this
		authorizeHttpRequests(auth->auth.anyRequest().authenticated())
		//enable basic authentication
		.httpBasic(withDefaults());
		return http.build();
		
	}
	
	

}
