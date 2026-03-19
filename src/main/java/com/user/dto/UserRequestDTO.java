package com.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {
	
	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 25, message = "The name must be between 2 and 25 characters long")
	private String name;
	@NotBlank(message = "Email is required")
	@Email(message = "Email format is not valid")
	private String email;
	
	public UserRequestDTO() {
		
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
	
	  @Override
	    public String toString() {
	        return "UserRequestDTO{" +
	                "name='" + name + '\'' +
	                ", email='" + email + '\'' +
	                '}';
	    }
	
	
	

}
