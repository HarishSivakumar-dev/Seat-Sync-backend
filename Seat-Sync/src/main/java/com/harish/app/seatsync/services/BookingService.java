package com.harish.app.seatsync.services;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.harish.app.seatsync.repos.BookingRepo;


@Service
public class BookingService
{
	private BookingRepo repo;
	private RedisTemplate<String, Object> redis;
	
	public BookingService(BookingRepo repo, RedisTemplate<String, Object> redis)
	{
		this.repo=repo;
		this.redis=redis;
	}
	
}
