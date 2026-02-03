package com.produccion.clases.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder;


@Entity
@Table(name="producto")
public class Producto{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name = "nombre")
	private String nombre;
	@Column(name = "tipocultivo")
	private Integer tipocultivo;
	@Column(name = "nombre_gondola")
	private String nombre_gondola;
	
	public Producto() {}

	public Producto(Integer id, String nombre, Integer tipocultivo, String nombre_gondola){
		this.id = id;
		this.nombre = nombre;
		this.tipocultivo = tipocultivo;
		this.nombre_gondola = nombre_gondola;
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

	public Integer getTipocultivo() {
		return tipocultivo;
	}

	public void setTipocultivo(Integer tipocultivo) {
		this.tipocultivo = tipocultivo;
	}

	public void setNombre_gondola(String nombre_gondola) {
		this.nombre_gondola = nombre_gondola;
	}

	public String getNombre_gondola() {
		return nombre_gondola;
	}

	@Override
	public String toString() {
		return "Producto{" +
				"id=" + id +
				", nombre='" + nombre + '\'' +
				", tipocultivo=" + tipocultivo +
				", nombre_gondola='" + nombre_gondola + '\'' +
				'}';
	}


}
