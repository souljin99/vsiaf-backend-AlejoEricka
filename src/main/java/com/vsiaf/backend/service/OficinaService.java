package com.vsiaf.backend.service;

import com.vsiaf.backend.dto.OficinaRequest;
import com.vsiaf.backend.dto.OficinaResponse;
import com.vsiaf.backend.model.Oficina;
import com.vsiaf.backend.repository.OficinaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository repo;
    private final Integer entidad;
    private final String unidad;

    public OficinaService(OficinaRepository repo,
                          @Value("${vsiaf.entidad}") Integer entidad,
                          @Value("${vsiaf.unidad}") String unidad) {
        this.repo = repo;
        this.entidad = entidad;
        this.unidad = unidad;
    }

    @Transactional(readOnly = true)
    public List<OficinaResponse> listar() {
        return repo.findAllByOrderByCodOficAsc().stream().map(OficinaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public OficinaResponse obtener(Integer codOfic) {
        return OficinaResponse.from(buscar(codOfic));
    }

    @Transactional
    public synchronized OficinaResponse crear(OficinaRequest req) {
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una oficina con ese nombre");
        }
        Oficina o = new Oficina();
        o.setCodOfic(repo.maxCodOfic() + 1);   // CODOFIC automatico
        o.setNombre(nombre);
        o.setObservacion(req.observacion());
        o.setEntidad(entidad);                  // contexto institucional automatico
        o.setUnidad(unidad);
        o.setActivo(true);
        return OficinaResponse.from(repo.save(o));
    }

    @Transactional
    public OficinaResponse modificar(Integer codOfic, OficinaRequest req) {
        Oficina o = buscar(codOfic);
        String nombre = req.nombre().trim();
        if (repo.existsByNombreIgnoreCaseAndCodOficNot(nombre, codOfic)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una oficina con ese nombre");
        }
        o.setNombre(nombre);
        o.setObservacion(req.observacion());
        return OficinaResponse.from(repo.save(o));
    }

    @Transactional
    public OficinaResponse cambiarEstado(Integer codOfic, boolean activo) {
        Oficina o = buscar(codOfic);
        o.setActivo(activo);
        return OficinaResponse.from(repo.save(o));
    }

    private Oficina buscar(Integer codOfic) {
        return repo.findByCodOfic(codOfic).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Oficina " + codOfic + " no encontrada"));
    }
}
