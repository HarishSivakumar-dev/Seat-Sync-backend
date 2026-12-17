package com.harish.app.seatsync.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.*;
import com.harish.app.seatsync.dtos.StadiumCreationDto;
import com.harish.app.seatsync.dtos.StadiumDetailsResponseDto;
import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Stadium;
import com.harish.app.seatsync.models.Stands;
import com.harish.app.seatsync.repos.MatchesRepo;
import com.harish.app.seatsync.repos.StadiumRepo;

@Service
public class AdminService
{
	private StadiumRepo repo; 
	private MatchesRepo mr;
	public AdminService(StadiumRepo repo)
	{
		this.repo=repo;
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
	
	public String insertMatches()
	{
		Optional<Match> isMath= mr.findByStadiumAndDateAndMatchStartTimeLessThanAndMatchEndTimeGreaterThan(null, null,null, null);
		if(isMath.isEmpty())
		{
			Match mt= new Match();
			return "true";
		}
		else
		{
			return "false";
		}
	}

}
