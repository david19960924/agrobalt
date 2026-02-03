package com.produccion.clases.util.formularios;

import com.produccion.clases.entidades.Insumo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormRegistrarInsumo {
	private Integer id;
	private Integer id_insumo;
	private String fecha;
	private float cantidad;
	private float precio_unitario;
	private Integer idplantacion;

	public FormRegistrarInsumo() {
		
	}

	public Insumo getNewInsumo(){
		return new Insumo(id, id_insumo, cantidad, precio_unitario, getDatefecha());
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getId_insumo() {
		return id_insumo;
	}

	public void setId_insumo(int id_insumo) {
		this.id_insumo = id_insumo;
	}

	public String getFecha() {
		return fecha;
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

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public float getCantidad() {
		return cantidad;
	}

	public void setCantidad(float cantidad) {
		this.cantidad = cantidad;
	}

	public float getPrecio_unitario() {
		return precio_unitario;
	}

	public void setPrecio_unitario(float precio_unitario) {
		this.precio_unitario = precio_unitario;
	}

	public void setIdplantacion(int idplantacion) {
		this.idplantacion = idplantacion;
	}

	public int getIdplantacion() {
		return idplantacion;
	}

	@Override
	public String toString() {
		return "FormularioRegistrarInsumo{" +
				"id_insumo=" + id_insumo +
				", fecha='" + fecha + '\'' +
				", cantidad=" + cantidad +
				", precio_unitario=" + precio_unitario +
				", idplantacion=" + idplantacion +
				'}';
	}
}
