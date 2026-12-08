package com.LocalMind.LocalMind.Model;

import java.time.Instant;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "users")
@NoArgsConstructor 
@Getter
@Setter 
public class User {
	@Id 
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private long id;

	@Column (name = "name", nullable = false)
	private String name;
	@Column (name = "email", nullable = false, unique = true)
	private String email;
	@Column (name = "password_hash")
	private String passwordHash;
	@Column (name = "created_at", nullable = false)
	private Instant createdAt;

	public User(String name, String email) {
		this.name = name;
		this.email = email;
	}
}
