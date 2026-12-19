package com.harish.app.seatsync.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harish.app.seatsync.models.Seats;

public interface SeatRepo extends JpaRepository<Seats, Integer>
{

}
