package com.deloitte.its.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.dto.IssueDTO;
import com.deloitte.its.dto.LoginUserRequestDTO;
import com.deloitte.its.dto.LoginUserResponseDTO;
import com.deloitte.its.dto.RegisterUserRequestDTO;
import com.deloitte.its.dto.RegisterUserResponseDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.service.UserService;

/**
 * REST controller for user management endpoints.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	private UserService userservice;

	public UserController(UserService userservice) {
		this.userservice = userservice;
	}

	@GetMapping("/all")
	public List<User> getAllUsers() {
		log.info("API call: GET /api/users/all - retrieving all users");
		List<User> users = userservice.getAllUsers();
		log.debug("Retrieved {} users", users.size());
		return users;
	}
	
	@GetMapping("/{id}")
	public Optional<User> getUserById(@PathVariable int id){
		return userservice.getUserById(id);
	}
	
	@GetMapping("/owner/{id}/issues")
	public List<IssueDTO> getIssuesByOwnerId(@PathVariable int id){
		return userservice.getAllIssuesByUserId(id, "owner");
	}
	
	@GetMapping("/assignee/{id}/issues")
	public List<IssueDTO> getIssuesByAssigneeId(@PathVariable int id){
		return userservice.getAllIssuesByUserId(id, "assignee");
	}

}
