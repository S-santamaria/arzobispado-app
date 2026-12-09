package com.arzobispado.backend.dto;

import com.arzobispado.backend.model.RolUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long usuarioId;
    private String nombreCompleto;
    private RolUsuario rol;
}
