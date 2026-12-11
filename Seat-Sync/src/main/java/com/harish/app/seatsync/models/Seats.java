package com.harish.app.seatsync.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name="seats", uniqueConstraints= {@jakarta.persistence.UniqueConstraint(columnNames= {"match_id", "seat_number"})})
public class Seats
{
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id; 
	
	private String seatNumber;
	
	private boolean isAvailable;
	
	@ManyToOne
	private Stadium stadium;
	@ManyToOne
	private Stands stand;
	@ManyToOne
	private Match matchId;
	
	@Version
	private int version;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}
	
	
}
