package com.LocalMind.LocalMind.Service;

import org.springframework.stereotype.Service;

import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Model.User;
import com.LocalMind.LocalMind.Repository.UserRepository;
import com.LocalMind.LocalMind.Mapper.UserMapper;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserService(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	} 

	public UserResponse register(UserRequest request) {
		User user = this.userMapper.toEntity(request);

		User savedUser = this.userRepository.save(user);
		return this.userMapper.toResponse(savedUser);
	}
}
