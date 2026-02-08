// Adapatador de entrada REST ya que conversa con el dominio
package com.example.hexagonal_users_api.infraestructure.adapter.in.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hexagonal_users_api.application.dto.UserResponse;
import com.example.hexagonal_users_api.application.mapper.UserResponseMapper;
import com.example.hexagonal_users_api.domain.model.User;
import com.example.hexagonal_users_api.domain.port.in.GetAllUsersUseCase;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Adaptador de entrada REST
 * Recibe peticiones HTTP y las traduce a llamadas del dominio
 * Devuelve DTOs, NO modelos de dominio
 */
@RestController
@RequestMapping("/api")
public class UserController {
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final UserResponseMapper userResponseMapper;

    public UserController(GetAllUsersUseCase getAllUsersUseCase, UserResponseMapper userResponseMapper) {
        this.getAllUsersUseCase = getAllUsersUseCase;
        this.userResponseMapper = userResponseMapper;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = getAllUsersUseCase.getAllUsers(); // Baja hasta abajo y sube con el resultado
        List<UserResponse> listResponses = users.stream()
            .map(userResponseMapper::toResponse)
            .collect(Collectors.toList());
        return ResponseEntity.ok(listResponses);
    }
}
