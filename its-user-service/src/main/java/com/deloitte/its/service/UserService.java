package com.deloitte.its.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.its.dto.IssueDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.exception.UserAlreadyExistsException;
import com.deloitte.its.exception.UserNotFoundException;

/**
 * Service interface for user operations.
 */
public interface UserService {
	
	/**
	 * Get all users.
	 * @return list of all users
	 */
	public List<User> getAllUsers() ;
	
	/**
	 * Get user by id.
	 * @param id user id
	 * @return optional containing the user if found
	 */
	public Optional<User> getUserById(int id) throws UserNotFoundException;
	
	public User getUserByEmail(String email) throws UserNotFoundException;
	
	public User addUser(User user) throws UserAlreadyExistsException;
	
	public User updateUser(User user) throws UserNotFoundException;
	
	public void deleteUser(int id) throws UserNotFoundException;
	
	public List<IssueDTO> getAllIssuesByUserId(int id, String role);
}
