package com.harish.app.seatsync.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
	private AuthenticationManager manager;
	private DaoAuthenticationProvider provider;
	
	public SecurityConfig(AuthenticationManager manager)
	{
		this.manager=manager;
	}
	
	@Bean
	public SecurityFilterChain secConfig(HttpSecurity sec)
	{
		return sec.csrf(r->r.disable())
				  .httpBasic(r->r.disable())
				  .authenticationManager(manager)
				  .authorizeHttpRequests(r->r.requestMatchers("/api/register","/api/login").permitAll()
													.anyRequest().authenticated())
				  .build();
	}
	
	@Bean
	public AuthenticationManager authManager(HttpSecurity sec)
	{
		return sec.getSharedObject(AuthenticationManagerBuilder.class)
				  .authenticationProvider(provider)
				  .build();
	}
	
	@Bean
	public DaoAuthenticationProvider authProvider(UserDetailsService userDetailsService, PasswordEncoder encoder)
	{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(encoder);
		return provider;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder(10);
	}
}
