package com.merket.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity //anotacion para albergar infomacion de la siguiente clase que es una entidad de datos CLIENTES
@Table(name="clientes")
public class Cliente {
    @Id
    private String usuario;
    private String password;
    private String nombre;
    private String direccion;
    private String email;

    public Cliente() {
    }

    public Cliente(String usuario, String password, String nombre, String direccion, String email) {
        this.usuario = usuario;
        this.password = password;
        this.nombre = nombre;
        this.direccion = direccion;
        this.email = email;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
