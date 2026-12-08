package com.LocalMind.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LocalMind.LocalMind.Model.User;
import com.LocalMind.LocalMind.Service.UserService;

@RestController
public class UserController {
	@Autowired 
	private UserService userService;

	@PostMapping ("/register")
	public ResponseEntity<User> reginsterUser(@RequestBody User user) {
		User savedUser = this.userService.register(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}
}