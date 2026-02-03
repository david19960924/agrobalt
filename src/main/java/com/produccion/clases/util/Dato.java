package com.produccion.clases.util;

public class Dato {
	private String datoX;
	private float datoY;
	
	public Dato() {}

	public Dato(String label, Float valor) {
		this.datoX = label;
		this.datoY = valor;
	}

	public String getDatoX() {
		return datoX;
	}

	public void setDatoX(String datoX) {
		this.datoX = datoX;
	}

	public float getDatoY() {
		return datoY;
	}

	public void setDatoY(float datoY) {
		this.datoY = datoY;
	}

	@Override
	public String toString() {
		return "Dato{" +
				"datoX='" + datoX + '\'' +
				", datoY=" + datoY +
				'}';
	}
}
