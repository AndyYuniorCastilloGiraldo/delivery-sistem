package com.auth.auth_service.service;

import com.auth.auth_service.dto.request.LoginRequest;
import com.auth.auth_service.dto.request.RegisterRequest;
import com.auth.auth_service.dto.response.LoginResponse;
import com.auth.auth_service.dto.response.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse crearUsuario(RegisterRequest request, Long rolId);

    UsuarioResponse registrar(RegisterRequest request);
    
    LoginResponse login(LoginRequest request);

    List<UsuarioResponse> listar();

    UsuarioResponse obtenerPorId(Long id);

    UsuarioResponse obtenerPorEmail(String email);

    UsuarioResponse actualizarPorEmail(String email, RegisterRequest request);

    void asignarRol(Long usuarioId, Long rolId);

    void eliminar(Long id);
}