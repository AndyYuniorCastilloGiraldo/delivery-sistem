package com.auth.auth_service.controller;


import com.auth.auth_service.dto.request.RegisterRequest;
import com.auth.auth_service.dto.response.UsuarioResponse;
import com.auth.auth_service.service.UsuarioService;


import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;


import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {


    private final UsuarioService usuarioService;


    @GetMapping("/me")
    public ResponseEntity<UsuarioResponse> obtenerMiPerfil(
            Authentication authentication
    ){

        String email = authentication.getName();


        return ResponseEntity.ok(
                usuarioService.obtenerPorEmail(email)
        );
    }



    @PutMapping("/me")
    public ResponseEntity<UsuarioResponse> actualizarMiPerfil(
            Authentication authentication,
            @Valid @RequestBody RegisterRequest request
    ){

        String email = authentication.getName();


        return ResponseEntity.ok(
                usuarioService.actualizarPorEmail(
                        email,
                        request
                )
        );
    }




    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> crearUsuario(
            @Valid @RequestBody RegisterRequest request,
            @RequestParam Long rolId
    ){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        usuarioService.crearUsuario(
                                request,
                                rolId
                        )
                );
    }





    @GetMapping("/list")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios(){


        return ResponseEntity.ok(
                usuarioService.listar()
        );
    }



    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> obtenerPorId(
            @PathVariable Long id
    ){


        return ResponseEntity.ok(
                usuarioService.obtenerPorId(id)
        );
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id
    ){


        usuarioService.eliminar(id);


        return ResponseEntity
                .noContent()
                .build();
    }



    @PutMapping("/{usuarioId}/rol/{rolId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> asignarRol(
            @PathVariable Long usuarioId,
            @PathVariable Long rolId
    ){


        usuarioService.asignarRol(
                usuarioId,
                rolId
        );


        return ResponseEntity.ok(
                "Rol asignado correctamente"
        );
    }

}