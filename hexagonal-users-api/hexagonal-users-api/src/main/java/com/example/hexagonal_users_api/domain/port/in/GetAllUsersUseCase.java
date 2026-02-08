// contrato de entrada o puerto de entrada
// el caso de uso o lo que quiere exponer el dominio
package com.example.hexagonal_users_api.domain.port.in;

import java.util.List;

import com.example.hexagonal_users_api.domain.model.User;

public interface GetAllUsersUseCase {
    List<User> getAllUsers();
}
