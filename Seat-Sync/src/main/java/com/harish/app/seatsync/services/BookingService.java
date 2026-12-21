package com.harish.app.seatsync.services;

import java.time.Duration;
import java.util.List;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.harish.app.seatsync.dtos.MatchDetailsDto;
import com.harish.app.seatsync.dtos.SeatBookingDetailsDto;
import com.harish.app.seatsync.dtos.SeatDetailsDto;
import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.User;
import com.harish.app.seatsync.repos.BookingRepo;
import com.harish.app.seatsync.repos.MatchesRepo;
import com.harish.app.seatsync.repos.SeatRepo;
import com.harish.app.seatsync.repos.UserDetailsRepo;


@Service
public class BookingService
{
	private BookingRepo repo;
	private RedisTemplate<String, Object> redis;
	private SeatRepo seat;
	private MatchesRepo rep;
	private UserDetailsRepo usr;
	
	public BookingService(BookingRepo repo, RedisTemplate<String, Object> redis, SeatRepo seat, MatchesRepo rep, UserDetailsRepo usr)
	{
		this.repo=repo;
		this.redis=redis;
		this.rep=rep;
		this.usr=usr;
		this.seat=seat;
	}
	
	public List<MatchDetailsDto> getAllMatches()
	{
		List<MatchDetailsDto> ls= rep.findAll()
									 .stream()
									 .map(r->{
										 
										 MatchDetailsDto dto= new MatchDetailsDto();
										 dto.setBookingStatus(r.getBookingStatus());
										 dto.setDate(r.getDate());
										 dto.setMatchEndTime(r.getMatchEndTime());
										 dto.setMatchStartTime(r.getMatchStartTime());
										 dto.setMatchStatus(r.getMatchStatus());
										 dto.setStadium(r.getStadium());
										 dto.setTeamA(r.getTeamA());
										 dto.setTeamB(r.getTeamB());
										 
										 return dto;
									 })
									 .toList();
		return ls;
	}
	
	public List<SeatDetailsDto> getAllSeatsForMatch(long matchId)
	{
		Match m= rep.findById(matchId).orElseThrow();
		
		List<SeatDetailsDto> st= seat.findByMatchId(m)
									 .stream()
									 .map(r->{
										 SeatDetailsDto dt= new SeatDetailsDto();
										 dt.setAvailable(r.isAvailable());
										 dt.setMatchId(r.getMatchId());
										 dt.setSeatNumber(r.getSeatNumber());
										 dt.setStadium(r.getStadium());
										 dt.setStand(r.getStand());
										 
										 return dt;
									 })
									 .toList();
		return st;
	}
	public String lockSeatTemporary(int seatId)
	{
		String s =SecurityContextHolder.getContext().getAuthentication().getName();
		User ur= usr.findByUserName(s);
		if(ur==null)
		{
			return null;
		}
		else
		{
			boolean res= redis.opsForValue().setIfAbsent("SEAT"+seatId, ur.getUserId(), Duration.ofMinutes(5));
			if(res)
			{
				return "SEAT RESERVED TEMPORARILY";
			}
			else
			{
				return "TRY AGAIN AFTER 5 MINUTES";
			}
		}
	}
	public String bookSeatForMatches(SeatBookingDetailsDto dto)
	{
		return null;
	}
	
}
