package com.harish.app.seatsync.dtos;

import java.util.List;

import com.harish.app.seatsync.models.Stands;

public class StadiumCreationDto
{
	private String name;
	private String location;
	private List<Stands> stands;
	
	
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
	public List<Stands> getStands() {
		return stands;
	}
	public void setStands(List<Stands> stands) {
		this.stands = stands;
	}
	
	
}
