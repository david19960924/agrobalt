package com.produccion.clases.util.formularios;

public class FormActualizarPlantacion {
	private int id;
	private int estado;
	private int canteros;
	
	public FormActualizarPlantacion() {}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getEstado() {
		return estado;
	}
	public void setEstado(int estado) {
		this.estado = estado;
	}
	public int getCanteros() {
		return canteros;
	}
	public void setCanteros(int canteros) {
		this.canteros = canteros;
	}
	@Override
	public String toString() {
		return "FormularioActualizarPlantacion [id=" + id + ", estado=" + estado + ", canteros=" + canteros + "]";
	}
	
	
}
