package com.harish.app.seatsync.dtos;

public class UserRegisterDto
{
	private String userName;
	private String password;
	private String email;
	private String phoneNumber;
	
	public UserRegisterDto(String userName, String password)
	{
		this.userName=userName;
		this.password=password;
	}
	
	public String getUserName()
	{
		return userName;
	}
	
	public void setUsername(String userName)
	{
		this.userName=userName;
	}
	
	public String getPassword()
	{
		return password;
	}
	
	public void setPassword(String password)
	{
		this.password=password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
}

