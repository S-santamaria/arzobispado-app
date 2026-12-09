package com.arzobispado.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class VisitaRequest {

    // Debe venir uno de los dos: recintoId (visita a un solo recinto) o rutaId (ruta completa).
    private Long recintoId;
    private Long rutaId;

    @NotNull
    private LocalDate fecha;

    @NotNull
    private LocalTime hora;

    @NotNull
    @Min(1)
    private Integer cantidadPersonas;

    private boolean requiereGuia;
}
