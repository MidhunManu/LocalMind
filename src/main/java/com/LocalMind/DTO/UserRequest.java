package com.LocalMind.DTO;

public record UserRequest(
	String name,
	String email,
	String password
) {}