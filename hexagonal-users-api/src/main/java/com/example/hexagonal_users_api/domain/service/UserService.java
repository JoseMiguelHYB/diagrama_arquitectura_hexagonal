package com.example.hexagonal_users_api.domain.service;

import java.util.List;

import com.example.hexagonal_users_api.domain.model.User;
import com.example.hexagonal_users_api.domain.port.in.GetAllUsersUseCase;
import com.example.hexagonal_users_api.domain.port.out.UserRepositoryPort;

// ❌ SIN @Service - El dominio debe ser PURO (sin dependencias de Spring)
public class UserService implements GetAllUsersUseCase {
    private final UserRepositoryPort userRepository;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepository = userRepositoryPort;
    }
    
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();    
    }    
}
