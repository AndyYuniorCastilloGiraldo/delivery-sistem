package com.auth.auth_service.service;

import java.util.List;

import com.auth.auth_service.model.Rol;

public interface RolService {
    
    Rol crear(Rol rol);

    List<Rol> listar();

    Rol obtenerPorId(Long id);
}
