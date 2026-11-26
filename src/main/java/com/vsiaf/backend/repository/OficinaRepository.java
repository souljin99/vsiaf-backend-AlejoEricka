package com.vsiaf.backend.repository;

import com.vsiaf.backend.model.Oficina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface OficinaRepository extends JpaRepository<Oficina, Long> {

    Optional<Oficina> findByCodOfic(Integer codOfic);

    List<Oficina> findAllByOrderByCodOficAsc();

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndCodOficNot(String nombre, Integer codOfic);

    @Query("select coalesce(max(o.codOfic), 0) from Oficina o")
    Integer maxCodOfic();
}
