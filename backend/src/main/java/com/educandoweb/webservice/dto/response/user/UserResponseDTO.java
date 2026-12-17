package com.educandoweb.webservice.dto.response.user;

import com.educandoweb.webservice.enums.UserStatus;
import com.educandoweb.webservice.model.User;

public record UserResponseDTO(
    Long id,
    String name,
    String email,
    String phone,
    UserStatus status
) {
    public UserResponseDTO(User entity) {
        this(entity.getId(), entity.getName(), entity.getEmail(), entity.getPhone(), entity.getStatus());
    }
}