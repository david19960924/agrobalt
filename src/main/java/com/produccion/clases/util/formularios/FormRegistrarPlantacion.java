package com.produccion.clases.util.formularios;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormRegistrarPlantacion {
	private int idplanta;
	private String fecha;
	private int canteros;
	private int cuadro;
	
	public FormRegistrarPlantacion() {}

	public int getIdplanta() {
		return idplanta;
	}

	public void setIdplanta(int idplanta) {
		this.idplanta = idplanta;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public int getCanteros() {
		return canteros;
	}

	public void setCanteros(int canteros) {
		this.canteros = canteros;
	}

	public int getCuadro() {
		return cuadro;
	}

	public void setCuadro(int cuadro) {
		this.cuadro = cuadro;
	}
	
	public Date getDatefecha() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		try {
			return dateFormat.parse(fecha);
		} catch (ParseException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String toString() {
		return "FormularioRegistrarPlantacion [idplanta=" + idplanta + ", fecha=" + fecha + ", canteros=" + canteros
				+ ", cuadro=" + cuadro + "]";
	}
	
	
}
