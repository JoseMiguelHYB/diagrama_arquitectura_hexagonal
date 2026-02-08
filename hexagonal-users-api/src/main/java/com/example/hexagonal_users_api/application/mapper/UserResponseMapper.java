package com.example.hexagonal_users_api.application.mapper;

import org.springframework.stereotype.Component;

import com.example.hexagonal_users_api.application.dto.UserResponse;
import com.example.hexagonal_users_api.domain.model.User;

/**
 * Mapper para convertir User del dominio a UserResponse (DTO para la API)
 * Separa la representación interna del dominio de la externa (JSON)
 */
@Component
public class UserResponseMapper {
    
    public UserResponse toResponse(User user) {
        if (user == null) return null;
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }
}
