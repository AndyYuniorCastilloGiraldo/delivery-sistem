package com.auth.auth_service.controller;



import com.auth.auth_service.dto.request.LoginRequest;
import com.auth.auth_service.dto.request.RegisterRequest;
import com.auth.auth_service.dto.response.LoginResponse;
import com.auth.auth_service.dto.response.UsuarioResponse;
import com.auth.auth_service.service.UsuarioService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UsuarioService usuarioService;



    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(
            @Valid @RequestBody RegisterRequest request
    ){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        usuarioService.registrar(request)
                );
    }



    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ){

        return ResponseEntity
                .ok(
                        usuarioService.login(request)
                );
    }

}