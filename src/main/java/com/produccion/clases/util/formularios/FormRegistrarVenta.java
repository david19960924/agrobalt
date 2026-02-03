package com.produccion.clases.util.formularios;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class FormRegistrarVenta {
	private int id_cliente;
	private String fecha;
	private List<FormPedido> pedidos;
	
	public FormRegistrarVenta() {
	}


	public int getId_cliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	
	
	public List<FormPedido> getPedidos() {
		return pedidos;
	}

	public void setPedidos(List<FormPedido> pedidos) {
		this.pedidos = pedidos;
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
		for (FormPedido formularioPedido : pedidos) {
			System.out.println(formularioPedido.toString());
		}
		
		return "FormularioRegistrarVenta [id_cliente=" + id_cliente + ", fecha=" + fecha + "]";
	}

}
