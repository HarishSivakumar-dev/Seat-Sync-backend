package com.harish.app.seatsync.dtos;

import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Stadium;
import com.harish.app.seatsync.models.Stands;

public class SeatBookingDetailsDto
{
	private String seatNumber;
	private boolean isAvailable;
	private Stadium stadium;
	private Stands stand;
	private Match matchId;
	
	
	public String getSeatNumber() {
		return seatNumber;
	}
	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public Stadium getStadium() {
		return stadium;
	}
	public void setStadium(Stadium stadium) {
		this.stadium = stadium;
	}
	public Stands getStand() {
		return stand;
	}
	public void setStand(Stands stand) {
		this.stand = stand;
	}
	public Match getMatchId() {
		return matchId;
	}
	public void setMatchId(Match matchId) {
		this.matchId = matchId;
	}
	
}
