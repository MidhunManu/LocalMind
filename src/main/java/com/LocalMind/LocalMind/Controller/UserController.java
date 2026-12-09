package com.LocalMind.LocalMind.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LocalMind.LocalMind.DTO.UserLoginRequest;
import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Service.UserService;

@RestController
public class UserController {
	@Autowired 
	private UserService userService;

	@GetMapping("/health")
	public String health() {
		return "healthy";
	}

	@PostMapping ("/register")
	public ResponseEntity<UserResponse> reginsterUser(@RequestBody UserRequest user) {
		UserResponse savedUser = this.userService.register(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}

	@PostMapping ("/login")
	public ResponseEntity<String> loginUser(@RequestBody UserLoginRequest request) {
		return this.userService.login(request) ?
			ResponseEntity.ok("ok")
			: ResponseEntity.status(HttpStatus.FORBIDDEN).body("forbidden");
	}
}
