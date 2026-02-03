package com.produccion.clases.entidades;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name="inventario")
public class Insumo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name="cantidad")
	private Float cantidad;
	@Column(name="preciounitario")
	private Float preciounitario;
	@Column(name="fecha")
	private Date fecha;
	@ManyToOne
	@JoinColumn(name = "insumoid")
	private TipoDeInsumo insumo;

	public Insumo() {}

	public Insumo(TipoDeInsumo insumo, Float cantidad, Float preciounitario, Date fecha) {
		this.cantidad = cantidad;
		this.preciounitario = preciounitario;
		this.fecha = fecha;
		this.insumo = insumo;
	}

	public Insumo(Integer idTipoInsumo, Float cantidad, Float preciounitario, Date fecha) {
		this.cantidad = cantidad;
		this.preciounitario = preciounitario;
		this.fecha = fecha;
		this.insumo = new TipoDeInsumo();
		this.insumo.setId(idTipoInsumo);
	}

	public Insumo(int id, float cantidad, float preciounitario, Date fecha, TipoDeInsumo insumo){
		this.id = id;
		this.cantidad = cantidad;
		this.preciounitario = preciounitario;
		this.fecha = fecha;
		this.insumo = insumo;
	}

	public Insumo(Integer id, Integer idTipoInsumo, Float cantidad, Float preciounitario, Date fecha){
		this.id = id;
		this.insumo = new TipoDeInsumo(idTipoInsumo, null, null,null);
		this.preciounitario = preciounitario;
		this.cantidad = cantidad;
		this.fecha = fecha;
	}

	public Float getCantidad() {
		return cantidad;
	}


	public void setCantidad(Float cantidad) {
		this.cantidad = cantidad;
	}


	public Float getPreciounitario() {
		return preciounitario;
	}


	public void setPreciounitario(Float preciounitario) {
		this.preciounitario = preciounitario;
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	
	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	
	public Float totalCosto() {
		return cantidad * preciounitario;
	}

	public TipoDeInsumo getInsumo() {
		return insumo;
	}

	public void setInsumo(TipoDeInsumo insumo) {
		this.insumo = insumo;
	}

	@Override
	public String toString() {
		return "Inventario{" +
				"id=" + id +
				", cantidad=" + cantidad +
				", preciounitario=" + preciounitario +
				", fecha=" + fecha +
				", insumo=" + insumo +
				'}';
	}
}
