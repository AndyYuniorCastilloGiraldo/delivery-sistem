package com.auth.auth_service.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsignarRolRequest {

    private Long usuarioId;

    private Long rolId;
}