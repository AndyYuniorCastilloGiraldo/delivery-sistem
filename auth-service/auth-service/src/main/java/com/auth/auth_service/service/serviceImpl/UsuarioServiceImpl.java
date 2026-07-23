package com.auth.auth_service.service.serviceImpl;

import com.auth.auth_service.dto.request.LoginRequest;
import com.auth.auth_service.dto.request.RegisterRequest;
import com.auth.auth_service.dto.response.LoginResponse;
import com.auth.auth_service.dto.response.UsuarioResponse;
import com.auth.auth_service.exeption.EmailAlreadyExistsException;
import com.auth.auth_service.exeption.ResourceNotFoundException;

import com.auth.auth_service.mapper.UsuarioMapper;

import com.auth.auth_service.model.Rol;
import com.auth.auth_service.model.Usuario;

import com.auth.auth_service.repository.RolRepository;
import com.auth.auth_service.repository.UsuarioRepository;
import com.auth.auth_service.security.JwtService;
import com.auth.auth_service.service.UsuarioService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    private final RolRepository rolRepository;

    private final UsuarioMapper usuarioMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    @Override
    public UsuarioResponse registrar(RegisterRequest request) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {

            throw new EmailAlreadyExistsException(
                    "El correo ya está registrado");
        }

        Usuario usuario = usuarioMapper.toEntity(request);

        usuario.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        Rol rolCliente = rolRepository.findByNombre("CLIENTE")
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rol CLIENTE no encontrado"));

        usuario.setRoles(
                Set.of(rolCliente));

        usuario.setEstado(true);

        Usuario guardado = usuarioRepository.save(usuario);

        return usuarioMapper.toResponse(guardado);

    }

    // Crear usuario desde ADMIN
    @Override
    public UsuarioResponse crearUsuario(
            RegisterRequest request,
            Long rolId) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {

            throw new EmailAlreadyExistsException(
                    "El correo ya está registrado");
        }

        Usuario usuario = usuarioMapper.toEntity(request);

        usuario.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rol no encontrado"));

        usuario.setRoles(
                Set.of(rol));

        usuario.setEstado(true);

        return usuarioMapper
                .toResponse(
                        usuarioRepository.save(usuario));

    }

    // Perfil propio
    @Override
    public UsuarioResponse obtenerPorEmail(
            String email) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        return usuarioMapper.toResponse(usuario);

    }

    // Actualizar perfil propio
    @Override
    public UsuarioResponse actualizarPorEmail(
            String email,
            RegisterRequest request) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        usuario.setNombre(
                request.getNombre());

        usuario.setApellido(
                request.getApellido());

        if (request.getPassword() != null) {

            usuario.setPassword(
                    passwordEncoder.encode(
                            request.getPassword()));

        }

        return usuarioMapper
                .toResponse(
                        usuarioRepository.save(usuario));

    }

    @Override
    public List<UsuarioResponse> listar() {

        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toResponse)
                .toList();

    }

    @Override
    public UsuarioResponse obtenerPorId(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        return usuarioMapper.toResponse(usuario);

    }

    @Override
    public void asignarRol(
            Long usuarioId,
            Long rolId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rol no encontrado"));

        usuario.getRoles()
                .add(rol);

        usuarioRepository.save(usuario);

    }

    @Override
    public void eliminar(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        usuarioRepository.delete(usuario);

    }

    @Override
public LoginResponse login(LoginRequest request) {


    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
            )
    );


    Usuario usuario =
            usuarioRepository.findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Usuario no encontrado"
                    )
            );


    String token =
            jwtService.generateToken(
                    usuario.getEmail()
            );


    Set<String> roles = usuario.getRoles()
            .stream()
            .map(Rol::getNombre)
            .collect(Collectors.toSet());


    return LoginResponse.builder()
            .token(token)
            .email(usuario.getEmail())
            .roles(roles)
            .build();

}
}