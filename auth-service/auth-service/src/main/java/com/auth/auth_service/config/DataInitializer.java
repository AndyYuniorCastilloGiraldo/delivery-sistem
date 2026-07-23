package com.auth.auth_service.config;

import com.auth.auth_service.model.Rol;
import com.auth.auth_service.model.Usuario;
import com.auth.auth_service.repository.RolRepository;
import com.auth.auth_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;


@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {


    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;



    @Override
    public void run(String... args) {


        crearRol(
                "ADMIN",
                "Administrador del sistema"
        );

        crearRol(
                "CLIENTE",
                "Usuario cliente"
        );

        crearRol(
                "REPARTIDOR",
                "Usuario repartidor"
        );


        crearUsuarioAdmin();

    }



    private void crearRol(
            String nombre,
            String descripcion
    ){

        if(!rolRepository.existsByNombre(nombre)){

            Rol rol = Rol.builder()
                    .nombre(nombre)
                    .descripcion(descripcion)
                    .build();

            rolRepository.save(rol);
        }

    }



    private void crearUsuarioAdmin(){


        if(!usuarioRepository.existsByEmail("andy@gmail.com")){


            Rol adminRol = rolRepository.findByNombre("ADMIN")
                    .orElseThrow();


            Usuario usuario = Usuario.builder()
                    .nombre("Andy")
                    .apellido("Admin")
                    .email("andy@gmail.com")
                    .password(
                            passwordEncoder.encode("2007")
                    )
                    .estado(true)
                    .fechaCreacion(LocalDateTime.now())
                    .roles(Set.of(adminRol))
                    .build();


            usuarioRepository.save(usuario);

        }

    }

}