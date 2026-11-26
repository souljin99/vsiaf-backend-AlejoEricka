package com.vsiaf.backend.dto;

import jakarta.validation.constraints.NotNull;

public record EstadoRequest(@NotNull(message = "activo es obligatorio") Boolean activo) {
}
