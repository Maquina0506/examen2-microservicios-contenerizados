package com.itm.calendario.dominio.dtos;

import java.time.LocalDate;

public class CalendarioDiaDto {

    private Integer id;
    private LocalDate fecha;
    private Integer tipoId;
    private String tipo;
    private String descripcion;

    public CalendarioDiaDto() {
    }

    public CalendarioDiaDto(Integer id, LocalDate fecha, Integer tipoId, String tipo, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.tipoId = tipoId;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getTipoId() {
        return tipoId;
    }

    public void setTipoId(Integer tipoId) {
        this.tipoId = tipoId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
