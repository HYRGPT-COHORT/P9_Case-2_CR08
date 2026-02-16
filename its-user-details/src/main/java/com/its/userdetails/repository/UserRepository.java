package com.its.userdetails.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.userdetails.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	public User findByEmail(String email);

	public User findByEmailAndPassword(String email, String password);

	Optional<User> findByName(String name);
}
