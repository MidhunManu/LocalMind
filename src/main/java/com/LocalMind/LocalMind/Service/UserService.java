package com.LocalMind.LocalMind.Service;

import org.springframework.stereotype.Service;

import com.LocalMind.LocalMind.DTO.UserLoginRequest;
import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Model.User;
import com.LocalMind.LocalMind.Repository.UserRepository;
import com.LocalMind.LocalMind.exception.UserNotFoundException;
import com.LocalMind.LocalMind.Mapper.UserMapper;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.jaxb.PageAdapter;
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
		User user = this.userRepository.findByEmail(request.email()).orElseThrow(() -> new UserNotFoundException());
		return this.passwordEncoder.matches(request.password(), user.getPasswordHash());
	}

	public List<UserResponse> index(int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
		return this.userRepository.findAll(pageable)
			.stream()
			.map(this.userMapper::toResponse)
			.toList();
	}

	public UserResponse show(long id) {
		User user = this.userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
		return this.userMapper.toResponse(user);
	}
}
