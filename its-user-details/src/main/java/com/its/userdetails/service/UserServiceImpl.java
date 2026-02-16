package com.its.userdetails.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.its.userdetails.dto.IssueDTO;
import com.its.userdetails.dto.LoginRequestDTO;
import com.its.userdetails.dto.UserSummaryDto;
import com.its.userdetails.entity.User;
import com.its.userdetails.exceptions.UnauthorizedAccessException;
import com.its.userdetails.exceptions.UserAlreadyExistsException;
import com.its.userdetails.exceptions.UserNotFoundException;
import com.its.userdetails.feign.IssueFeign;
import com.its.userdetails.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private UserRepository userRepository;
	private final IssueFeign issueFeign;

	public UserServiceImpl(UserRepository userRepository, IssueFeign issueFeign) {
		this.userRepository = userRepository;
		this.issueFeign = issueFeign;
	}

	@Override
	public List<UserSummaryDto> getAllUsers() {
		return userRepository.findAll().stream().map(u -> new UserSummaryDto(u.getName(), u.getEmail(), u.getRole()))
				.toList();
	}

	@Override
	public Optional<User> registerNewUser(User user) throws UserAlreadyExistsException {
		if (userRepository.findByEmail(user.getEmail()) != null) {
			throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists");
		}
		return Optional.of(userRepository.save(user));
	}

	@Override
	public Optional<User> authenticateUser(LoginRequestDTO loginRequestDTO)
			throws UnauthorizedAccessException, UserNotFoundException {
		User user = userRepository.findByEmailAndPassword(loginRequestDTO.getEmail(), loginRequestDTO.getPassword());
		if (user != null) {
			if (user.getRole().equalsIgnoreCase(loginRequestDTO.getRole())) {
				return Optional.of(user);
			} else {
				throw new UnauthorizedAccessException("Invalid Credentials or role mismatch");
			}
		} else {
			throw new UserNotFoundException(
					"Invalid Credentials. User with email " + loginRequestDTO.getEmail() + " not found.");
		}

	}

	@Override
	public Optional<User> getUserById(Integer id) {
		return userRepository.findById(id);
	}
	
	
	//feign methods..
	@Override
	  public List<IssueDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException {
	    userRepository.findById(userId)
	      .orElseThrow(() -> new UserNotFoundException("User with " + userId + " not found"));
	    return issueFeign.getIssuesByAssignee(userId);
	  }

	  @Override
	  public List<IssueDTO> getIssuesByUserName(String name) throws UserNotFoundException {
	    User user = userRepository.findByName(name)
	      .orElseThrow(() -> new UserNotFoundException("User with name " + name + " not found"));
	    return issueFeign.getIssuesByAssignee(user.getUser_id());
	  }

}
