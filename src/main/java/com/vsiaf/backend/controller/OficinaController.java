package com.vsiaf.backend.controller;

import com.vsiaf.backend.dto.EstadoRequest;
import com.vsiaf.backend.dto.OficinaRequest;
import com.vsiaf.backend.dto.OficinaResponse;
import com.vsiaf.backend.service.OficinaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@Tag(name = "Oficinas", description = "OFICINA: GET, Nuevo+Guardar (POST), Modificar+Guardar (PUT), Activar/Inactivar (PATCH). "
        + "El alta pide solo nombre y observacion; CODOFIC y contexto institucional se asignan automaticamente. "
        + "El nombre no se repite y tiene maximo 65 caracteres.")
public class OficinaController {

    private final OficinaService service;

    public OficinaController(OficinaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "OFICINA - Consultar oficinas")
    public List<OficinaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{codOfic}")
    @Operation(summary = "OFICINA - Consultar por CODOFIC")
    public OficinaResponse obtener(@PathVariable Integer codOfic) {
        return service.obtener(codOfic);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "OFICINA - Nuevo + Guardar")
    public OficinaResponse crear(@Valid @RequestBody OficinaRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{codOfic}")
    @Operation(summary = "OFICINA - Modificar + Guardar")
    public OficinaResponse modificar(@PathVariable Integer codOfic, @Valid @RequestBody OficinaRequest req) {
        return service.modificar(codOfic, req);
    }

    @PatchMapping("/{codOfic}/estado")
    @Operation(summary = "OFICINA - Activar / Inactivar")
    public OficinaResponse cambiarEstado(@PathVariable Integer codOfic, @Valid @RequestBody EstadoRequest req) {
        return service.cambiarEstado(codOfic, req.activo());
    }
}
