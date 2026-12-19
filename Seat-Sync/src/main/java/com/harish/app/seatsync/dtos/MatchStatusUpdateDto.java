package com.harish.app.seatsync.dtos;

public class MatchStatusUpdateDto
{
	private long matchId;
	private String MatchStatus;
	private String BookingStatus;
	
	public String getMatchStatus() {
		return MatchStatus;
	}
	public void setMatchStatus(String matchStatus) {
		MatchStatus = matchStatus;
	}
	public String getBookingStatus() {
		return BookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		BookingStatus = bookingStatus;
	}
	public long getMatchId()
	{
		return matchId;
	}
	public void setMatchId(long matchId)
	{
		this.matchId=matchId;
	}
	
}
