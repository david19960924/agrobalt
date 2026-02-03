package com.produccion.clases.util.formularios;

public class FormPedido {
	private int id;
	private int id_plantacion;
	private int id_producto;
	private int cantidad;
	private int id_venta;
	private float precio;
	
	public FormPedido() {
		
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}

	public int getId_producto() {
		return id_producto;
	}

	public void setId_venta(int id_venta) {
		this.id_venta = id_venta;
	}

	public int getId_venta() {
		return id_venta;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId_plantacion() {
		return id_plantacion;
	}
	
	public Integer getIdPlantacion() {
		if(id_plantacion == 0) {
			return -1;
		}
		return id_plantacion;
	}

	public void setId_plantacion(int id_plantacion) {
		this.id_plantacion = id_plantacion;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public String toString() {
		return "FormularioPedido [id=" + id + ", id_plantacion=" + id_plantacion + ", cantidad=" + cantidad + "]";
	}

	

}
