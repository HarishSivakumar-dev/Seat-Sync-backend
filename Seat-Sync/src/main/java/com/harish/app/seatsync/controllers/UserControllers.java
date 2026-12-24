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
import com.harish.app.seatsync.dtos.MatchBookDto;
import com.harish.app.seatsync.dtos.MatchDetailsDto;
import com.harish.app.seatsync.dtos.SeatBookingDetailsDto;
import com.harish.app.seatsync.dtos.SeatDetailsDto;
import com.harish.app.seatsync.dtos.UserLoginDto;
import com.harish.app.seatsync.dtos.UserRegisterDto;
import com.harish.app.seatsync.services.BookingProxyService;
import com.harish.app.seatsync.services.BookingService;
import com.harish.app.seatsync.services.UserService;

@RestController
@RequestMapping("/api")
public class UserControllers
{
	private UserService userDetailsService;
	private BookingService book;
	private BookingProxyService ser;
	
	public UserControllers(UserService userDetailsService, BookingService book, BookingProxyService ser)
	{
		this.userDetailsService=userDetailsService;
		this.book=book;
		this.ser=ser;
	}
	
	@PostMapping("/register")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<String> registerUser(@RequestBody UserRegisterDto dto)
	{
		String responseMessage = userDetailsService.registerUser(dto);
		return ResponseEntity.ok(responseMessage);
	}
	
	@PostMapping("/login")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<String> loginUser(@RequestBody UserLoginDto dto)
	{
		String responseMessage= userDetailsService.loginUser(dto);
		return ResponseEntity.ok(responseMessage);
	}
	
	@PostMapping("/match/book")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<String> bookTicketForMatches(@RequestBody MatchBookDto dto)
	{
		return null;
	}
	
	@GetMapping("/matches/all")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<List<MatchDetailsDto>> getAllMatches()
	{
		List<MatchDetailsDto> mat= book.getAllMatches();
		return ResponseEntity.status(HttpStatus.OK).body(mat);
	}
	
	@GetMapping("/seats/match/{matchId}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<List<SeatDetailsDto>> getAllSeatsForMatch(@PathVariable long matchId)
	{
		List<SeatDetailsDto> res= book.getAllSeatsForMatch(matchId);
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}
	
	@PutMapping("/seat/lock/{seatId}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<String> lockSeat(@PathVariable String seatId)
	{
		String hold= book.lockSeatTemporary(seatId);
		return ResponseEntity.status(HttpStatus.OK).body(hold);
	}
	
	@PostMapping("/seat/book")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<String> bookSeat(@RequestBody SeatBookingDetailsDto dto)
	{
		String bk= ser.bookForTickets(dto);
		return ResponseEntity.status(HttpStatus.OK).body(bk);
	}
}
