package com.arzobispado.backend.dto;

import com.arzobispado.backend.model.EstadoRecinto;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CambiarEstadoRequest {

    @NotNull
    private EstadoRecinto estado;
}
