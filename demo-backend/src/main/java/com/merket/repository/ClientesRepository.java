package com.merket.repository;

import com.merket.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Cliente,String> {
    Cliente findByUsuarioAndPassword(String usuario, String password);

}
