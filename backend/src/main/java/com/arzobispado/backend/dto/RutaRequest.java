package com.arzobispado.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RutaRequest {

    @NotBlank
    private String titulo;

    private String descripcion;

    // Ids de recintos en el orden en que se quieren visitar.
    // Ej: [1, 2, 5] -> Parada 1 = recinto 1, Parada 2 = recinto 2, Parada 3 = recinto 5.
    @NotEmpty
    private List<Long> recintoIds;
}
