package com.LocalMind.LocalMind.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.LocalMind.LocalMind.DTO.UserRequest;
import com.LocalMind.LocalMind.DTO.UserResponse;
import com.LocalMind.LocalMind.Model.User;

@Mapper (componentModel = "spring")
public interface UserMapper {
	@Mapping (target = "id", ignore = true)
	@Mapping (target = "passwordHash", ignore = true)
	@Mapping (target = "createdAt", ignore = true)
	User toEntity(UserRequest request);

	UserResponse toResponse(User user);
}
