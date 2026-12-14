package com.harish.app.seatsync.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.harish.app.seatsync.dtos.CustomUserDetails;
import com.harish.app.seatsync.dtos.UserLoginDto;
import com.harish.app.seatsync.dtos.UserRegisterDto;
import com.harish.app.seatsync.models.User;
import com.harish.app.seatsync.repos.UserDetailsRepo;

@Service
public class UserService implements UserDetailsService
{
	private UserDetailsRepo userDetailsRepo;
	
	private AuthenticationManager manager;
	
	public UserService(AuthenticationManager manager)
	{
		this.manager=manager;
	}
	
	BCryptPasswordEncoder bc= new BCryptPasswordEncoder(10);

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		User user = userDetailsRepo.findByUserName(username);
		
		CustomUserDetails customUserDetails = new CustomUserDetails(user);
		return customUserDetails;
	}

	public String registerUser(UserRegisterDto dto)
	{
		User user = new User();
		user.setUserName(dto.getUserName());
		user.setPassword(bc.encode(dto.getPassword()));
		user.setEmail(dto.getEmail());
		user.setPhoneNumber(dto.getPhoneNumber());
		
		userDetailsRepo.save(user);
		
		return "User registered successfully";
	}
	
	public String loginUser(UserLoginDto dto)
	{
		try
		{
			manager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUserName(), dto.getPassword()));
			return "LOGIN SUCCESSFUL";
		}
		catch(Exception e)
		{
			throw e;
		}
		
	}

}
