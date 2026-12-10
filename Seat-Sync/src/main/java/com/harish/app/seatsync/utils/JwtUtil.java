package com.harish.app.seatsync.utils;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.harish.app.seatsync.models.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil
{
	@Value("${jwt.secret}")
	private String SECRET_KEY;
	
	public String generateToken(User user)
	{
		SecretKey key= Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
		
		List<String> ls= user.getRoles().stream()
									.map(r->r.getRoleName())
									.toList();
		return Jwts.builder()
				   .subject(user.getUserName())
				   .signWith(key)
				   .claim("role", ls)
				   .issuedAt(new Date())
				   .expiration(Date.from(LocalDateTime.now().plusMinutes(30).atZone(java.time.ZoneId.systemDefault()).toInstant()))
				   .compact();
	}
	
	public boolean verifyToken(String token)
	{
		SecretKey key= Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
		return Jwts.parser().decryptWith(key).build().parseSignedClaims(token)!=null;
	}
	
	public List<String> getRolesFromToken(String token)
	{
		SecretKey key= Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
		List<?> ls=Jwts.parser().decryptWith(key).build().parseSignedClaims(token).getPayload().get("role", List.class);
		return ls.stream().map(r->r.toString()).toList();
				
	}
}
