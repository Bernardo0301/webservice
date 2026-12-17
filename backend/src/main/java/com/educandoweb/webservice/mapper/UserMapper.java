package com.educandoweb.webservice.mapper;

import org.springframework.stereotype.Component;

import com.educandoweb.webservice.dto.request.user.UserRequestDTO;
import com.educandoweb.webservice.dto.response.user.UserResponseDTO;
import com.educandoweb.webservice.model.User;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO dto) {
        User entity = new User();
        entity.setName(dto.name());
        entity.setEmail(dto.email());
        entity.setPhone(dto.phone());
        entity.setPassword(dto.password());
        return entity;
    }

    public UserResponseDTO toResponse(User entity) {
        return new UserResponseDTO(
            entity.getId(),
            entity.getName(),
            entity.getEmail(),
            entity.getPhone(),
            entity.getStatus()
        );
    }

    public void updateEntity(User entity, UserRequestDTO dto) {
        entity.setName(dto.name());
        entity.setEmail(dto.email());
        entity.setPhone(dto.phone());
    }
}