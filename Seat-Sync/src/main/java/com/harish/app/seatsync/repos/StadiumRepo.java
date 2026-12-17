package com.harish.app.seatsync.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.harish.app.seatsync.models.Stadium;

@Repository
public interface StadiumRepo extends JpaRepository<Stadium, Long>
{
	
}
