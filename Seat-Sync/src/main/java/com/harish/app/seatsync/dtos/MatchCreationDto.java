package com.harish.app.seatsync.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.harish.app.seatsync.models.Stadium;

public class MatchCreationDto 
{
	private String teamA;
	private String teamB;
	private LocalDateTime matchStartTime;
	private LocalDateTime matchEndTime;
	private LocalDate date;
	private Stadium stadium;
	
	public String getTeamA() {
		return teamA;
	}
	public void setTeamA(String teamA) {
		this.teamA = teamA;
	}
	public String getTeamB() {
		return teamB;
	}
	public void setTeamB(String teamB) {
		this.teamB = teamB;
	}
	public LocalDateTime getMatchStartTime() {
		return matchStartTime;
	}
	public void setMatchStartTime(LocalDateTime matchStartTime) {
		this.matchStartTime = matchStartTime;
	}
	public LocalDateTime getMatchEndTime() {
		return matchEndTime;
	}
	public void setMatchEndTime(LocalDateTime matchEndTime) {
		this.matchEndTime = matchEndTime;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Stadium getStadium() {
		return stadium;
	}
	public void setStadium(Stadium stadium) {
		this.stadium = stadium;
	}
	
	

}
