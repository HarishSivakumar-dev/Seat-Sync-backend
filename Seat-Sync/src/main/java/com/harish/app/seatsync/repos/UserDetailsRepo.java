package com.harish.app.seatsync.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.harish.app.seatsync.models.User;

@Repository
public interface UserDetailsRepo extends JpaRepository<com.harish.app.seatsync.models.User, Long>
{
	User findByUserName(String username);
}
