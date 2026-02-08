package com.example.hexagonal_users_api.infraestructure.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;

import com.example.hexagonal_users_api.domain.model.User;
import com.example.hexagonal_users_api.infraestructure.adapter.out.persistence.entity.UserEntity;

@Component
public class UserMapper {
    public User toDomain(UserEntity entity) {
        if (entity == null) return null;
        return new User(
            entity.getId(),
            entity.getName(),
            entity.getEmail()
        );
    }
    
    public UserEntity toEntity(User user) {
        if (user == null) return null;
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        return entity;
    }


}
