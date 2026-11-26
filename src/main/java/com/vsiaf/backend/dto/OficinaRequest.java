package com.vsiaf.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// El alta pide solo nombre y observacion
public record OficinaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 65, message = "El nombre admite maximo 65 caracteres")
        String nombre,

        @Size(max = 255, message = "La observacion admite maximo 255 caracteres")
        String observacion) {
}
