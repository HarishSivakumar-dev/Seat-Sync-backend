package com.harish.app.seatsync.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.harish.app.seatsync.dtos.UserLoginDto;
import com.harish.app.seatsync.dtos.UserRegisterDto;
import com.harish.app.seatsync.models.User;
import com.harish.app.seatsync.models.Role;
import com.harish.app.seatsync.repos.RoleRepo;
import com.harish.app.seatsync.repos.UserDetailsRepo;

@Service
public class UserService
{
	private UserDetailsRepo userDetailsRepo;
	private AuthenticationManager manager;
	private RoleRepo role;
	
	public UserService(AuthenticationManager manager, UserDetailsRepo userDetailsRepo, RoleRepo role)
	{
		this.manager=manager;
		this.userDetailsRepo=userDetailsRepo;
		this.role=role;
	}
	
	BCryptPasswordEncoder bc= new BCryptPasswordEncoder(10);

	public String registerUser(UserRegisterDto dto)
	{
		User user = new User();
		user.setUserName(dto.getUserName());
		user.setPassword(bc.encode(dto.getPassword()));
		user.setEmail(dto.getEmail());
		user.setPhoneNumber(dto.getPhoneNumber());
		
		Role rol= role.findByRoleName("ROLE_USER");
		
		List<Role> ls= new ArrayList<>();
		ls.add(rol);
		user.setRoles(ls);
		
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
