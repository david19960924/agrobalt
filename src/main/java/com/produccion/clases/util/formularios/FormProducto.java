package com.produccion.clases.util.formularios;

import jakarta.persistence.criteria.CriteriaBuilder;

public class FormProducto {
    private Integer id;
    private String nombre;
    private Integer tipo_cultivo;
    private String nombre_gondola;

    public FormProducto(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getTipo_cultivo() {
        return tipo_cultivo;
    }

    public void setTipo_cultivo(Integer tipo_cultivo) {
        this.tipo_cultivo = tipo_cultivo;
    }

    public String getNombre_gondola() {
        return nombre_gondola;
    }

    public void setNombre_gondola(String nombre_gondola) {
        this.nombre_gondola = nombre_gondola;
    }

    @Override
    public String toString() {
        return "FormProducto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", tipo_cultivo=" + tipo_cultivo +
                ", nombre_gondola='" + nombre_gondola + '\'' +
                '}';
    }
}
