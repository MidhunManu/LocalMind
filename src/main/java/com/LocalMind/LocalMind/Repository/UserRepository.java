package com.LocalMind.LocalMind.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LocalMind.LocalMind.Model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
