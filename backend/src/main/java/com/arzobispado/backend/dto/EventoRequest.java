package com.arzobispado.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EventoRequest {

    @NotNull
    private Long recintoId;

    @NotBlank
    private String titulo;

    private String descripcion;

    @NotNull
    private LocalDate fecha;

    private String tipo;
}
