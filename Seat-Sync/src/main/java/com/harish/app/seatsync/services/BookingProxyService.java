package com.harish.app.seatsync.services;

import org.springframework.stereotype.Service;
import com.harish.app.seatsync.dtos.SeatBookingDetailsDto;

@Service
public class BookingProxyService
{
	private BookingService ser;
	
	public BookingProxyService(BookingService ser)
	{
		this.ser=ser;
	}
	
	public String bookForTickets(SeatBookingDetailsDto dto)
	{
		int count=0;
		
		boolean res=false;
		while(count<3)
		{
			try
			{
				ser.bookSeatForMatches(dto);	
				res=true;
				break;
			}
			catch(Exception e)
			{
				count++;
				System.out.println("Attempting again ! " + "count "+count);
			}
		}
		
		if(res)
		{
			return "BOOKED";
		}
		else
		{
			return "FALSE";
		}
	}
}
