package com.its.userdetails.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginResponseDTO {
	@NotBlank
	@Size(min = 2, max = 100)
	private String name;

	@NotBlank
	@Email
	private String email;

	@NotBlank
	private String role;
	
	public LoginResponseDTO()
	{
		super();
	}

	public LoginResponseDTO(String name, String email, String role) {
		super();
		this.name = name;
		this.email = email;
		this.role = role;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "LoginResponseDTO [name=" + name + ", email=" + email + ", role=" + role + "]";
	}
	
	
}
