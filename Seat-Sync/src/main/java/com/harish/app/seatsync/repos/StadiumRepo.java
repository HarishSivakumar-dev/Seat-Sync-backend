package com.harish.app.seatsync.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harish.app.seatsync.models.Stadium;

public interface StadiumRepo extends JpaRepository<Stadium, Long>
{

}
