package com.produccion.clases.util.formularios;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormRegistrarActividad {
	private Integer id;
	private String fecha;
	private Integer actividad;
	private Integer tiempo;
	private Integer idplantacion;
	private Integer idtrabajador;
	private Integer pagohora;

	public FormRegistrarActividad() {}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return id;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Integer getActividad() {
		return actividad;
	}

	public void setActividad(int actividad) {
		this.actividad = actividad;
	}

	public Integer getTiempo() {
		return tiempo;
	}

	public void setTiempo(int tiempo) {
		this.tiempo = tiempo;
	}

	public void setIdplantacion(int idplantacion) {
		this.idplantacion = idplantacion;
	}

	public Integer getIdplantacion() {
		return idplantacion;
	}

	public Integer getIdtrabajador() {
		return idtrabajador;
	}

	public void setIdtrabajador(int idtrabajador) {
		this.idtrabajador = idtrabajador;
	}

	public Integer getPagohora() {
		return pagohora;
	}

	public void setPagohora(int pagohora) {
		this.pagohora = pagohora;
	}

	public Date getFechaDate() {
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
		return "FormRegistrarActividad{" +
				"fecha='" + fecha + '\'' +
				", actividad=" + actividad +
				", tiempo=" + tiempo +
				", idplantacion=" + idplantacion +
				", idtrabajador=" + idtrabajador +
				", pagohora=" + pagohora +
				'}';
	}
}
