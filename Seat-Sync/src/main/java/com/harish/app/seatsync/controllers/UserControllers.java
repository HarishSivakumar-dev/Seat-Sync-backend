package com.harish.app.seatsync.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.harish.app.seatsync.dtos.MatchBookDto;
import com.harish.app.seatsync.dtos.UserLoginDto;
import com.harish.app.seatsync.dtos.UserRegisterDto;
import com.harish.app.seatsync.services.UserService;

@RestController
@RequestMapping("/api")
public class UserControllers
{
	private UserService userDetailsService;
	
	public UserControllers(UserService userDetailsService)
	{
		this.userDetailsService=userDetailsService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody UserRegisterDto dto)
	{
		String responseMessage = userDetailsService.registerUser(dto);
		return ResponseEntity.ok(responseMessage);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody UserLoginDto dto)
	{
		String responseMessage= userDetailsService.loginUser(dto);
		return ResponseEntity.ok(responseMessage);
	}
	
	@PostMapping("/match/book")
	public ResponseEntity<String> bookTicketForMatches(@RequestBody MatchBookDto dto)
	{
		return null;
	}
}
