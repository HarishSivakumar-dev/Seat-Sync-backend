package com.harish.app.seatsync.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.harish.app.seatsync.dtos.MatchCreationDto;
import com.harish.app.seatsync.dtos.MatchStatusUpdateDto;
import com.harish.app.seatsync.dtos.StadiumCreationDto;
import com.harish.app.seatsync.dtos.StadiumDetailsResponseDto;
import com.harish.app.seatsync.models.Stands;
import com.harish.app.seatsync.services.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminControllers 
{
	public AdminService admin;
	public AdminControllers(AdminService admin)
	{
		this.admin=admin;
	}
	
	@PostMapping("/stadium/create")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> createStadium(@RequestBody StadiumCreationDto dto)
	{
		String res=admin.createStadium(dto);
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}
	@GetMapping("/stadium/get")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<StadiumDetailsResponseDto>> getALlStadiumDetails()
	{
		List<StadiumDetailsResponseDto> res= admin.getAllStadiumDetails();
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}
	@GetMapping("/stands/get")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Stands>> getAllStands(@PathVariable long id)
	{
		List<Stands> res= admin.getAllStandsForStadium(id);
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}
	@PostMapping("/match/create")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> insertMatches(@RequestBody MatchCreationDto dto)
	{
		String s= admin.insertMatches(dto);
		return ResponseEntity.status(HttpStatus.OK).body(s);
	}
	@PutMapping("/match/update")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateMatchFields(@RequestBody MatchStatusUpdateDto dto)
	{
		String df= admin.updateMatchFields(dto);
		return ResponseEntity.status(HttpStatus.OK).body(df);
	}
}
