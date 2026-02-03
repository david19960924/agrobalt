package com.produccion.clases.entidades;

import jakarta.persistence.*;


@Entity
@Table(name="insumo")
public class TipoDeInsumo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name = "nombre")
	private String nombre;
	@Column(name = "unidad")
	private String unidad;
	@Column(name = "categoria")
	private String categoria;
	public TipoDeInsumo() {}
	
	public TipoDeInsumo(String nombre, String unidad, String categoria) {
		this.nombre = nombre;
		this.unidad = unidad;
		this.categoria = categoria;
	}

	public TipoDeInsumo(Integer id, String nombre, String unidad, String categoria){
		this.id = id;
		this.nombre = nombre;
		this.unidad = unidad;
		this.categoria = categoria;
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

	public String getUnidad() {
		return unidad;
	}

	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	@Override
	public String toString() {
		return "TipoDeInsumo{" +
				" ID=" + id +
				", nombre='" + nombre + '\'' +
				", unidad='" + unidad + '\'' +
				", categoria='" + categoria + '\'' +
				'}';
	}

	public String toStringCombox() {
		return id + " - " + nombre;
	}


}
