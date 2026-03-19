package com.user.service;

import com.user.controller.UserController;
import com.user.entity.User;

import java.util.List;

import org.springframework.stereotype.Service;

import com.user.repositories.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;

	}

	public   List<User> getAllUsers() {
		return userRepository.findAll();

	}

}
