package com.its.userdetails.controller;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.userdetails.dto.LoginRequestDTO;
import com.its.userdetails.dto.LoginResponseDTO;
import com.its.userdetails.dto.UserSummaryDto;
import com.its.userdetails.entity.User;
import com.its.userdetails.exceptions.UnauthorizedAccessException;
import com.its.userdetails.exceptions.UserAlreadyExistsException;
import com.its.userdetails.exceptions.UserNotFoundException;
import com.its.userdetails.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

	// Get a service instance
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	Environment env;

	// 1. Retrieve a list of all users.
	@GetMapping("/all")
	public ResponseEntity<?> getAllUsers() {
		List<UserSummaryDto> users = userService.getAllUsers();
		if (users.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No users found");
		}
		return ResponseEntity.ok(users);
	}

	// 2. Create a new user.
	@PostMapping("/register")
	   public ResponseEntity<?> registerNewUser(@RequestBody @Valid User user) throws UserAlreadyExistsException {
		   return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerNewUser(user));
	}

	// 3. Authenticate a user and log them in.
	@PostMapping("/validate")
	public ResponseEntity<?> authenticateUser(@RequestBody @Valid LoginRequestDTO loginRequestDTO)
			throws UnauthorizedAccessException, UserNotFoundException {
		System.out.println("User service is running on port: " + env.getProperty("server.port"));
		Optional<User> loggedInUser = userService.authenticateUser(loginRequestDTO);

		if (loggedInUser.isPresent()) {

			LoginResponseDTO loginResponseDTO = modelMapper.map(loggedInUser, LoginResponseDTO.class);
			return ResponseEntity.ok(loginResponseDTO);

		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
		}
	}

	// 4. Retrieve details of a specific user by user ID.
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable Integer id) throws UserNotFoundException {
		Optional<User> u = userService.getUserById(id);
		if (u.isPresent()) {
			LoginResponseDTO loginResponseDTO = modelMapper.map(u, LoginResponseDTO.class);
			return ResponseEntity.ok(loginResponseDTO);
		} else {
			throw new UserNotFoundException("User with " + id + " not found");
		}
	}

	// 5. Retrieve issues assigned to a specific user by userID. – Inter service
	// communication
	@GetMapping("/{userId}/issues")
	public ResponseEntity<?> getIssuesByUserId(@PathVariable Integer userId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}

	// 6. Retrieve issues assigned to a specific user by username. – Inter service
	// communication
	@GetMapping("/name/{name}/issues")
	public ResponseEntity<?> getIssuesByUserName(@PathVariable String name) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUserName(name));
	}
}
