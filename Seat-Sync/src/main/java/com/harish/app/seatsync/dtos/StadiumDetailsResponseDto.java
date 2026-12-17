package com.harish.app.seatsync.dtos;

public class StadiumDetailsResponseDto 
{
	private long id;
	private String name;
	private String location;
	private int noOfStands;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getNoOfStands() {
		return noOfStands;
	}
	public void setNoOfStands(int noOfStands) {
		this.noOfStands = noOfStands;
	}
	
}
