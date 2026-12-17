package com.educandoweb.webservice.dto.response.user;

import com.educandoweb.webservice.enums.UserStatus;

public record UserResponseDTO(
    Long id,
    String name,
    String email,
    String phone,
    UserStatus status
) {}