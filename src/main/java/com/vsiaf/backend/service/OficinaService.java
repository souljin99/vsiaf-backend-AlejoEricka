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

import java.time.LocalDate;
import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository repo;
    private final Integer entidad;
    private final String unidad;
    private final String usuario;

    public OficinaService(OficinaRepository repo,
                          @Value("${vsiaf.entidad}") Integer entidad,
                          @Value("${vsiaf.unidad}") String unidad,
                          @Value("${vsiaf.usuario:admin}") String usuario) {
        this.repo = repo;
        this.entidad = entidad;
        this.unidad = unidad;
        this.usuario = usuario;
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
        auditar(o);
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
        auditar(o);
        return OficinaResponse.from(repo.save(o));
    }

    @Transactional
    public OficinaResponse cambiarEstado(Integer codOfic, boolean activo) {
        Oficina o = buscar(codOfic);
        o.setActivo(activo);
        auditar(o);
        return OficinaResponse.from(repo.save(o));
    }

    /** FEULT y USUAR: se actualizan en cada alta, modificacion o cambio de estado. */
    private void auditar(Oficina o) {
        o.setFeult(LocalDate.now());
        o.setUsuar(usuario.length() > 8 ? usuario.substring(0, 8) : usuario);
    }

    private Oficina buscar(Integer codOfic) {
        return repo.findByCodOfic(codOfic).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Oficina " + codOfic + " no encontrada"));
    }
}
