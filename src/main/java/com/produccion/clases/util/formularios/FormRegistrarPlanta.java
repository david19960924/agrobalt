package com.produccion.clases.util.formularios;

public class FormRegistrarPlanta {
	private String nombre;

	public FormRegistrarPlanta() {}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "FormularioRegistrarPlanta [nombre=" + nombre + "]";
	}
	
}
