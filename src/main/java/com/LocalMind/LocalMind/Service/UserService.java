package com.LocalMind.LocalMind.Service;

import org.springframework.stereotype.Service;

import com.LocalMind.LocalMind.DTO.UserLoginRequest;
import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Model.User;
import com.LocalMind.LocalMind.Repository.UserRepository;
import com.LocalMind.LocalMind.Mapper.UserMapper;

import java.time.Instant;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder;

	public UserService(
		UserRepository userRepository,
		UserMapper userMapper,
		PasswordEncoder passwordEncoder
	) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
		this.passwordEncoder = passwordEncoder;
	} 

	public UserResponse register(UserRequest request) {
		User user = this.userMapper.toEntity(request);
		String hashedPassword = this.passwordEncoder.encode(request.password());
		user.setPasswordHash(hashedPassword);
		user.setCreatedAt(Instant.now());
		User savedUser = this.userRepository.save(user);
		return this.userMapper.toResponse(savedUser);
	}

	public boolean login(UserLoginRequest request) {
		User user = this.userRepository.findByEmail(request.email()).orElseThrow();
		return this.passwordEncoder.matches(request.password(), user.getPasswordHash());
	}
}
