package com.arzobispado.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecintoRequest {

    @NotBlank
    private String nombre;

    @NotBlank
    private String direccion;

    private String comuna;

    @NotNull
    private Double latitud;

    @NotNull
    private Double longitud;

    private String horarioApertura;
    private String horarioCierre;
    private String descripcionHistorica;
    private String imagenUrl;
}
