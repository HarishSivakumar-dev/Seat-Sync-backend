package com.harish.app.seatsync.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Seats;

public interface SeatRepo extends JpaRepository<Seats, Integer>
{

	List<Seats> findByMatchId(Match m);
	
	Seats findBySeatNumber(String seatNo);

}
