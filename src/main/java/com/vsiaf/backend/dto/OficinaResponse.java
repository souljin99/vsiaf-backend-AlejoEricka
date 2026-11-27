package com.vsiaf.backend.dto;

import com.vsiaf.backend.model.Oficina;

import java.time.LocalDate;

public record OficinaResponse(
        Integer codOfic,
        String nombre,
        String observacion,
        Integer entidad,
        String unidad,
        boolean activo,
        LocalDate fechaUltimaModificacion,   // FEULT
        String usuario) {                    // USUAR

    public static OficinaResponse from(Oficina o) {
        return new OficinaResponse(o.getCodOfic(), o.getNombre(), o.getObservacion(),
                o.getEntidad(), o.getUnidad(), o.isActivo(),
                o.getFeult(), o.getUsuar());
    }
}
