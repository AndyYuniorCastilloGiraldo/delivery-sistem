package com.auth.auth_service.mapper;

import com.auth.auth_service.dto.request.RegisterRequest;
import com.auth.auth_service.dto.response.UsuarioResponse;
import com.auth.auth_service.model.Rol;
import com.auth.auth_service.model.Usuario;

import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UsuarioMapper {


    public Usuario toEntity(RegisterRequest request) {

        return Usuario.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .password(request.getPassword())
                .estado(true)
                .build();
    }


    public UsuarioResponse toResponse(Usuario usuario) {

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .estado(usuario.getEstado())
                .roles(
                    usuario.getRoles()
                            .stream()
                            .map(Rol::getNombre)
                            .collect(Collectors.toSet())
                )
                .build();
    }
}