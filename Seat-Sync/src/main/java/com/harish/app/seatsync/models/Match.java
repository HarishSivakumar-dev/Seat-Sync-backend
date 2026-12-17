package com.harish.app.seatsync.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="matches")
public class Match
{
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	
	private String teamA;
	private String teamB;
	private LocalDateTime matchStartTime;
	private LocalDateTime matchEndTime;
	private LocalDate date;
	private String matchStatus;
	private String bookingStatus;
	@ManyToOne
	private Stadium stadium;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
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
	public String getMatchStatus() {
		return matchStatus;
	}
	public void setMatchStatus(String matchStatus) {
		this.matchStatus = matchStatus;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	public void setStadium(Stadium stadium)
	{
		this.stadium=stadium;
	}	
	public Stadium getStadium()
	{
		return stadium;
	}
	public LocalDate getDate()
	{
		return date;
	}
	public void setDate(LocalDate date)
	{
		this.date=date;
	}

}
