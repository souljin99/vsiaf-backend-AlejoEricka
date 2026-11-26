package com.vsiaf.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "oficina")
public class Oficina {

    // id interno de PostgreSQL: nunca se expone en la API
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codofic", nullable = false, unique = true)
    private Integer codOfic;

    @Column(nullable = false, length = 65, unique = true)
    private String nombre;

    @Column(length = 255)
    private String observacion;

    private Integer entidad;
    private String unidad;

    @Column(nullable = false)
    private boolean activo = true;

    public Long getId() { return id; }
    public Integer getCodOfic() { return codOfic; }
    public void setCodOfic(Integer codOfic) { this.codOfic = codOfic; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public Integer getEntidad() { return entidad; }
    public void setEntidad(Integer entidad) { this.entidad = entidad; }
    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
