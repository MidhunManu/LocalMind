package com.LocalMind.LocalMind.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LocalMind.LocalMind.Model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
}
