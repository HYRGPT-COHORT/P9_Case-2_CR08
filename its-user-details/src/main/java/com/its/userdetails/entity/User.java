package com.its.userdetails.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int user_id;

	@Column
	@NotBlank
	private String role;

	@Column
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	@Pattern(
	  regexp = "^[A-Za-z][A-Za-z0-9._%+-]*@gmail\\.com$",
	  message = "Email must start with a letter and end with @gmail.com"
	)
	private String email;

	@Column
	@NotBlank
	@Size(min = 2, max = 100)
	private String name;

	@Column
	@NotBlank
	@Size(min = 6, max = 100)
	private String password;

	@Column
	@Size(max = 255)
	private String profile;

	public User() {
		super();
	}

	public User(int user_id, String role, String email, String name, String password, String profile) {
		super();
		this.user_id = user_id;
		this.role = role;
		this.email = email;
		this.name = name;
		this.password = password;
		this.profile = profile;
	}

	public int getUser_id() {
		return user_id;
	}

	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	@Override
	public String toString() {
		return "User [user_id=" + user_id + ", role=" + role + ", email=" + email + ", name=" + name + ", password="
				+ password + ", profile=" + profile + "]";
	}
	
	
}
