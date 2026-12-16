package com.harish.app.seatsync.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;

@Configuration
public class RedisConfig
{
	@Bean 
	public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory)
	{
		RedisTemplate<String, Object> rt= new RedisTemplate<>();
		rt.setConnectionFactory(factory);
		rt.setKeySerializer(new org.springframework.data.redis.serializer.StringRedisSerializer());
		rt.setValueSerializer(new JacksonJsonRedisSerializer<>(Object.class));
		
		return rt;
	}
}
