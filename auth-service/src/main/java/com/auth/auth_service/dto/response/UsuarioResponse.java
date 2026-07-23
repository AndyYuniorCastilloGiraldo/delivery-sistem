package com.auth.auth_service.dto.response;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponse {

    private Long id;

    private String nombre;

    private String apellido;

    private String email;

    private Boolean estado;

    private Set<String> roles;
}