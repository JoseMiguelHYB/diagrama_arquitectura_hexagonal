// En esta implementación, el dominio es completamente independiente de cualquier
//  framework o tecnología específica. No hay anotaciones de Spring ni dependencias directas de
//  Spring en esta clase. El dominio se centra únicamente en la lógica de negocio, mientras que las
//  dependencias externas (como el repositorio) se inyectan a través del constructor, lo que permite
//  una mayor flexibilidad y testabilidad.
package com.example.hexagonal_users_api.domain.usecase;

import java.util.List;

import com.example.hexagonal_users_api.domain.model.User;
import com.example.hexagonal_users_api.domain.port.in.GetAllUsersUseCase;
import com.example.hexagonal_users_api.domain.port.out.UserRepositoryPort;

// ❌ SIN @Service - El dominio debe ser PURO (sin dependencias de Spring)
public class GetAllUsersUseCaseImpl implements GetAllUsersUseCase {
    private final UserRepositoryPort userRepositoryPort;

    public GetAllUsersUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }
    
    @Override
    public List<User> getAllUsers() {
        return userRepositoryPort.findAll();
    }    
}
