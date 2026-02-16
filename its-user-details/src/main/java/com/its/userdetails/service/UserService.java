package com.its.userdetails.service;

import java.util.List;
import java.util.Optional;

import com.its.userdetails.dto.IssueDTO;
import com.its.userdetails.dto.LoginRequestDTO;
import com.its.userdetails.dto.UserSummaryDto;
import com.its.userdetails.entity.User;
import com.its.userdetails.exceptions.UnauthorizedAccessException;
import com.its.userdetails.exceptions.UserAlreadyExistsException;
import com.its.userdetails.exceptions.UserNotFoundException;

public interface UserService {

	List<UserSummaryDto> getAllUsers();

	Optional<User> registerNewUser(User user) throws UserAlreadyExistsException;

	Optional<User> authenticateUser(LoginRequestDTO loginRequestDTO)
			throws UnauthorizedAccessException, UserNotFoundException;

	Optional<User> getUserById(Integer id);

	
	
	List<IssueDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException;

	List<IssueDTO> getIssuesByUserName(String name) throws UserNotFoundException;
}
