package com.example.hexagonal_users_api.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.hexagonal_users_api.domain.port.in.GetAllUsersUseCase;
import com.example.hexagonal_users_api.domain.port.out.UserRepositoryPort;
import com.example.hexagonal_users_api.domain.service.UserService;

/**
 * Configuración de beans para inyección de dependencias
 * Conecta los puertos del dominio con sus implementaciones de infraestructura
 */
@Configuration
public class BeanConfiguration {
    
    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(UserRepositoryPort userRepositoryPort) {
        return new UserService(userRepositoryPort);
    }
}
