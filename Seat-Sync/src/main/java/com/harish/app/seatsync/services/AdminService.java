package com.harish.app.seatsync.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.*;
import com.harish.app.seatsync.dtos.MatchCreationDto;
import com.harish.app.seatsync.dtos.MatchStatusUpdateDto;
import com.harish.app.seatsync.dtos.StadiumCreationDto;
import com.harish.app.seatsync.dtos.StadiumDetailsResponseDto;
import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Seats;
import com.harish.app.seatsync.models.Stadium;
import com.harish.app.seatsync.models.Stands;
import com.harish.app.seatsync.repos.MatchesRepo;
import com.harish.app.seatsync.repos.SeatRepo;
import com.harish.app.seatsync.repos.StadiumRepo;

@Service
public class AdminService
{
	private StadiumRepo repo; 
	private MatchesRepo mr;
	private SeatRepo sr;
	
	public AdminService(StadiumRepo repo, MatchesRepo mr)
	{
		this.repo=repo;
		this.mr=mr;
	}
	
	public String createStadium(StadiumCreationDto dto)
	{
		Stadium st= new Stadium();
		st.setCreatedAt(LocalDate.now());
		st.setStands(dto.getStands());
		st.setUpdatedAt(LocalDate.now());
		st.setLocation(st.getLocation());
		st.setName(dto.getName());
		
		repo.save(st);
		
		return "Created";
	}
	
	public List<StadiumDetailsResponseDto> getAllStadiumDetails()
	{
		List<Stadium> all= repo.findAll();
				
		List<StadiumDetailsResponseDto> res= all.stream()
												.map(r->{
													StadiumDetailsResponseDto dt= new StadiumDetailsResponseDto();
													dt.setId(r.getId());
													dt.setLocation(r.getLocation());
													dt.setName(r.getName());
													dt.setNoOfStands(r.getStands().size());
													
													return dt;
												})
												.toList();
	
		return res;
	}
	
	public List<Stands> getAllStandsForStadium(long id)
	{
		Stadium std= repo.findById(id).orElseThrow();
		return std.getStands();
	}
	
	public String insertMatches(MatchCreationDto dto)
	{
		Optional<Match> isMath= mr.findByStadiumAndDateAndMatchStartTimeLessThanAndMatchEndTimeGreaterThan(dto.getStadium(),dto.getDate(),dto.getMatchEndTime(),dto.getMatchStartTime());
		
		if(isMath.isEmpty())
		{
			Match mt= new Match();
			mt.setBookingStatus("NOT OPEN");
			mt.setDate(dto.getDate());
			mt.setMatchEndTime(dto.getMatchEndTime());
			mt.setMatchStartTime(dto.getMatchStartTime());
			mt.setMatchStatus("NOT STARTED");
			mt.setStadium(dto.getStadium());
			mt.setTeamA(dto.getTeamA());
			mt.setTeamB(dto.getTeamB());
			
			mr.save(mt);
			
			return "true";
		}
		else
		{
			return "false";
		}
	}
	
	public String updateMatchFields(MatchStatusUpdateDto dto)
	{
		Match m= mr.findById(dto.getMatchId()).orElseThrow();
		
		if(dto.getBookingStatus().equals("OPEN"))
		{
			List<Stands> s = m.getStadium().getStands();
			
			List<Seats> st= new ArrayList<Seats>();
			
			for(Stands std : s)
			{
				int cpc= std.getCapacity();
				for(int i=0; i<cpc; i++)
				{
					Seats sts= new Seats();
					sts.setMatchId(m);
					sts.setAvailable(true);
					sts.setSeatNumber(std.getStandName()+"-0"+(i+1));
					sts.setStand(std);
					sts.setStadium(m.getStadium());
					
					st.add(sts);
				}
			}
			
			sr.saveAll(st);
			
		}
		
		m.setBookingStatus(dto.getBookingStatus());
		m.setMatchStatus(dto.getMatchStatus());
		
		mr.save(m);
		
		return "UPDATED";
	}

}
