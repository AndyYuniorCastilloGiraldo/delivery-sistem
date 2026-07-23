package com.auth.auth_service.security;

import com.auth.auth_service.model.Usuario;
import com.auth.auth_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class CustomUserDetailsService 
        implements UserDetailsService {


    private final UsuarioRepository usuarioRepository;



    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {


        Usuario usuario =
                usuarioRepository.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "Usuario no encontrado"
                    )
                );


        return new UserDetailsImpl(usuario);
    }
}