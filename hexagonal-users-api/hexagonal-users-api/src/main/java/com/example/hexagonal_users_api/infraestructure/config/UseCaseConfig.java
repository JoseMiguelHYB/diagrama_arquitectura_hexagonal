package com.example.hexagonal_users_api.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.hexagonal_users_api.domain.port.in.GetAllUsersUseCase;
import com.example.hexagonal_users_api.domain.port.out.UserRepositoryPort;
import com.example.hexagonal_users_api.domain.usecase.GetAllUsersUseCaseImpl;

/**
 * Configuración de beans para inyección de dependencias
 * Conecta los puertos del dominio con sus implementaciones de infraestructura
 */
@Configuration
public class UseCaseConfig {
    
    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(UserRepositoryPort userRepositoryPort) {
        return new GetAllUsersUseCaseImpl(userRepositoryPort);
    }
}
