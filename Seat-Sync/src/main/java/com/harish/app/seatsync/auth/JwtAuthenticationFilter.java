package com.harish.app.seatsync.auth;

import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.harish.app.seatsync.utils.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter
{
	private JwtUtil jwtAuth;
	
	public JwtAuthenticationFilter(JwtUtil jwtAuth)
	{
		this.jwtAuth=jwtAuth;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException
	{
		// TODO Auto-generated method stub
		
		String authHeader=request.getHeader("Authorization");
		if(request.getRequestURI()=="/api/register")
		{
			filterChain.doFilter(request, response);
			return;
		}
		
		if(authHeader==null || !authHeader.startsWith("Bearer "))
		{
			throw new ServletException("Missing or invalid Authorization header");
		}
		else
		{
			if(jwtAuth.verifyToken(authHeader.substring(7)))
			{
				filterChain.doFilter(request, response);
				return;
			}
			else
			{
				throw new ServletException("Invalid token");
			}
			
		}
	}

}
