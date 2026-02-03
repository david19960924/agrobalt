package com.produccion.clases.util.formularios;

public class FormNuevoInsumo {
	private String nombre;
	private String unidad;
	private String categoria;
	
	public FormNuevoInsumo(String nombre, String unidad, String categoria) {
		this.nombre = nombre;
		this.unidad = unidad;
		this.categoria = categoria;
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
		return "FormularioNuevoInsumo [nombre=" + nombre + ", unidad=" + unidad + "]";
	}
	
}

