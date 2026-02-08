package com.example.hexagonal_users_api.infraestructure.adapter.out.persistence;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.hexagonal_users_api.domain.model.User;
import com.example.hexagonal_users_api.domain.port.out.UserRepositoryPort;
import com.example.hexagonal_users_api.infraestructure.adapter.out.persistence.entity.UserEntity;
import com.example.hexagonal_users_api.infraestructure.adapter.out.persistence.mapper.UserMapper;
import com.example.hexagonal_users_api.infraestructure.adapter.out.persistence.repository.UserRepository;

/**
 * Adaptador de persistencia que implementa el puerto de salida UserRepositoryPort
 * Conecta el dominio con la tecnología JPA
 */
@Component
public class UserRepositoryAdapter implements UserRepositoryPort {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserRepositoryAdapter(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> entities = userRepository.findAll();
        return entities.stream()
                .map(userMapper::toDomain)
                .collect(Collectors.toList());
    }
}
