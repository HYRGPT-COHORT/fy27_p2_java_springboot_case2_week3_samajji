package com.deloitte.its.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.its.entity.User;

/**
 * Repository for User entity operations.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	/**
	 * Find user by email.
	 * @param email user email
	 * @return user with matching email
	 */
	public User findByEmail(String email);
}
