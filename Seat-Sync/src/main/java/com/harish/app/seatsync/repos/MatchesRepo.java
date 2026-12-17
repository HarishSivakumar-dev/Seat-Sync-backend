package com.harish.app.seatsync.repos;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Stadium;

public interface MatchesRepo extends JpaRepository<Match, Long>
{
	Optional<Match> findByStadiumAndMatchStartTimeLessThanAndMatchEndTimeGreaterThan(
		    														Stadium stadium,
		    														LocalDateTime newEndTime,
		    														LocalDateTime newStartTime
																				);
}
