package com.user.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.entity.User;
import com.user.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	private  final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/alls")
	 public ResponseEntity<List<User>> getUsers() {
		List<User> allUsers = userService.getAllUsers();
		return new ResponseEntity<List<User>>(allUsers, HttpStatus.OK); 
	}
	
	
	/*
	
	@GetMapping(path = "{id}")
	public String  getUserById( @PathVariable  int id) {
		return "http trigger to return one user with the id " + id; 
	}
//	}
///
 */
	
	
	

}
