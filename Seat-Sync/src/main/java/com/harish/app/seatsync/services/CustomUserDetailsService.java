package com.harish.app.seatsync.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.harish.app.seatsync.dtos.CustomUserDetails;
import com.harish.app.seatsync.models.User;
import com.harish.app.seatsync.repos.UserDetailsRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	private UserDetailsRepo userDetailsRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		User user = userDetailsRepo.findByUserName(username);
		
		CustomUserDetails customUserDetails = new CustomUserDetails(user);
		return customUserDetails;
	}
}
