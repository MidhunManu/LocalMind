package com.LocalMind.LocalMind.DTO;

import java.time.Instant;

public record ErrorResponse(
	String message,
	int statusCode,
	Instant instant
) {}
