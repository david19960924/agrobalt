package com.produccion.clases.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


@Entity
@Table(name="pedido")
public class Pedido{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name="cantidad")
	private Integer cantidad;
	@Column(name="precio")
	private Float precio;
	@Column(name="idplantacion")
	private Integer lote;
	@ManyToOne
    @JoinColumn(name = "idventa")
	@JsonIgnore
	private Venta venta;
	@ManyToOne
    @JoinColumn(name = "producto")
	private Producto producto;
	
	
	public Pedido() {}
	
	public Pedido(Integer cantidad, Venta venta, Producto producto, Integer plantacion) {
		super();
		this.cantidad = cantidad;
		this.venta = venta;
		this.lote = plantacion;
		this.producto = producto;
	}

	public Pedido(Long cantidad, Venta venta, Producto producto, Integer plantacion, Float precio) {
		super();
		this.cantidad = Math.toIntExact(cantidad);
		this.venta = venta;
		this.lote = plantacion;
		this.producto = producto;
		this.precio = precio;
	}

	public Pedido(Integer idProducto, Integer cantidad, Integer idVenta, Integer idPlantacion){
		super();
		this.producto = new Producto();
		this.producto.setId(idProducto);

		this.venta = new Venta();
		this.venta.setId(idVenta);

		this.cantidad = cantidad;
		this.lote = idPlantacion;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public Float getPrecio() {
		return precio;
	}

	public void setPrecio(Float precio) {
		this.precio = precio;
	}

	public Integer getLote() {
		return lote;
	}

	public void setLote(Integer lote) {
		this.lote = lote;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public void setVenta(Venta venta) {
		this.venta = venta;
	}

	public Venta getVenta() {
		return venta;
	}

	public float getMonto(){
		if (precio == null)
			return 0;
		return precio * cantidad;
	}

	@Override
	public String toString() {
		return "Pedido [id=" + id + ", cantidad=" + cantidad + ", precio=" + precio + ", lote=" + lote + ", producto=" + producto + "]";
	}

}
