package com.LocalMind.LocalMind.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.LocalMind.LocalMind.DTO.UserLoginRequest;
import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Service.UserService;

@RestController
@RequestMapping ("/users")
public class UserController {
	@Autowired 
	private UserService userService;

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

	@GetMapping
	public ResponseEntity<List<UserResponse>> index(
		@RequestParam (defaultValue = "0") int page,
		@RequestParam (defaultValue = "10") int size
	) {
		List<UserResponse> users = this.userService.index(page, size);
		return ResponseEntity.ok(users);
	}

	@GetMapping ("/{id}")
	public ResponseEntity<UserResponse> show(@PathVariable long id) {
		return ResponseEntity.ok(this.userService.show(id));
	}
}
