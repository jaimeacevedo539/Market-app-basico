package com.merket.service;

import com.merket.model.Cliente;

public interface ClientesService {
    Cliente autenticarCliente(String usuario, String password);
    boolean registrarCliente(Cliente cliente);
}
