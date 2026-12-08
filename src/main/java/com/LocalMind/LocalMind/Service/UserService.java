package com.LocalMind.LocalMind.Service;

import org.springframework.stereotype.Service;

import com.LocalMind.LocalMind.Model.User;
import com.LocalMind.LocalMind.Repository.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepository;
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	} 

	public User register(User user) {
		return this.userRepository.save(user);
	}
}
