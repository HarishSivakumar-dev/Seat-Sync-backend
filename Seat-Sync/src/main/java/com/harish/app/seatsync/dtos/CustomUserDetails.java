package com.harish.app.seatsync.dtos;

import java.util.Collection;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import com.harish.app.seatsync.models.User;

public class CustomUserDetails implements org.springframework.security.core.userdetails.UserDetails
{
	private static final long serialVersionUID = -7010870656572538864L;
	private User user;
	
	public CustomUserDetails(User user)
	{
		this.user = user;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities()
	{
		Collection<? extends GrantedAuthority> authorities = user.getRoles()
																 .stream()
																 .map(r->{
																	 SimpleGrantedAuthority authority = new SimpleGrantedAuthority(r.getRoleName());
																	 return authority;
																 })
																 .toList();
		return authorities;
	}

	@Override
	public @Nullable String getPassword()
	{
		return user.getPassword();
	}

	@Override
	public String getUsername() 
	{
		return user.getUserName();
	}

}
