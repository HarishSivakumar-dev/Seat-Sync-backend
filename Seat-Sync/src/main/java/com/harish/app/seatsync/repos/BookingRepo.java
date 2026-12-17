package com.harish.app.seatsync.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harish.app.seatsync.models.Bookings;

public interface BookingRepo extends JpaRepository<Bookings, Long>
{

}
