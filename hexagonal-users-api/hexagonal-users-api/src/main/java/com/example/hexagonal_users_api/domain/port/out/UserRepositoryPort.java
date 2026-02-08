// puerto de salida o contrato de salida
// interfaz que define qué necesita el dominio
package com.example.hexagonal_users_api.domain.port.out;

import java.util.List;
import com.example.hexagonal_users_api.domain.model.User;

public interface UserRepositoryPort {
    List<User> findAll();
}
