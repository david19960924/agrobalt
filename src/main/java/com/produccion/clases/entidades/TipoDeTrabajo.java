package com.produccion.clases.entidades;

import jakarta.persistence.*;

@Entity
@Table(name="actividades")
public class TipoDeTrabajo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name = "nombre")
	private String nombre;
	
	
	public TipoDeTrabajo() {
	}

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

	@Override
	public String toString() {
		return "Trabajo [id=" + id + ", nombre=" + nombre + "]";
	}

}
