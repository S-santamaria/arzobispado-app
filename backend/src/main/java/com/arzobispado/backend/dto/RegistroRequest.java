package com.arzobispado.backend.dto;

import com.arzobispado.backend.model.RolUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroRequest {

    @NotBlank
    private String nombreCompleto;

    @NotBlank
    @Email
    private String correo;

    @NotBlank
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String contrasena;

    @NotNull
    private RolUsuario rol;

    // Solo si rol == ENCARGADO
    private Long recintoAsignadoId;
}
