package com.harish.app.seatsync.repos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harish.app.seatsync.models.Match;
import com.harish.app.seatsync.models.Stadium;

public interface MatchesRepo extends JpaRepository<Match, Long>
{
	Optional<Match> findByStadiumAndDateAndMatchStartTimeLessThanAndMatchEndTimeGreaterThan(
		    														Stadium stadium,
		    														LocalDate date,
		    														LocalDateTime newEndTime,
		    														LocalDateTime newStartTime
																				);
}
