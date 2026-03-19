package com.user.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.user.entity.User;
import com.user.service.UserService;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

	@Mock
	private UserService userService;

	@InjectMocks
	private UserController userController;

	private User user1;
	private User user2;
	private List<User> userList;

	@BeforeEach
	void setUp() {
		user1 = new User("1", "David", "david@gmail.com");
		user2 = new User("2", "Jose", "jose@gmail.com");
		userList = Arrays.asList(user1, user2);
	}

	@Test
	void testGetUsers_ShouldReturnListOfUsersWhenExists() {

		when(userService.getAllUsers()).thenReturn(userList);

		ResponseEntity<List<User>> responseUsers = userController.getUsers();

		assertNotNull(responseUsers);
		assertEquals(HttpStatus.OK, responseUsers.getStatusCode());
		assertNotNull(responseUsers.getBody());
		assertEquals(2, responseUsers.getBody().size());

		User firstUser = responseUsers.getBody().get(0);
		assertEquals("1", firstUser.getId());
		assertEquals("David", firstUser.getName());
		assertEquals("david@gmail.com", firstUser.getEmail());

		User secondUser = responseUsers.getBody().get(1);
		assertEquals("2", secondUser.getId());
		assertEquals("Jose", secondUser.getName());
		assertEquals("jose@gmail.com", secondUser.getEmail());

		verify(userService, times(1)).getAllUsers();
	}

	@Test
	void testGetUsers_ShouldReturnEmptyList_WhenNoUsersExist() {

		when(userService.getAllUsers()).thenReturn(Collections.emptyList());
		ResponseEntity<List<User>> responseUsers = userController.getUsers();
		assertNotNull(responseUsers);
		assertEquals(HttpStatus.OK, responseUsers.getStatusCode());
		assertNotNull(responseUsers.getBody());
		assertTrue(responseUsers.getBody().isEmpty());

		verify(userService, times(1)).getAllUsers();

	}

	@Test
	void testGetUsers_ShouldReturnSingleUser_WhenOnlyOneUserExists() {

		List<User> singleUserList = Collections.singletonList(user1);
		when(userService.getAllUsers()).thenReturn(singleUserList);
		ResponseEntity<List<User>> response = userController.getUsers();
		assertNotNull(response);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertNotNull(response.getBody());
		assertEquals(1, response.getBody().size());
		assertEquals("David", response.getBody().get(0).getName());

		verify(userService, times(1)).getAllUsers();
	}

}