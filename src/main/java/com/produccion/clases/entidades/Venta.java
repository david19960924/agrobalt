package com.produccion.clases.entidades;



import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name="venta")
public class Venta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name = "fecha")
	private Date fecha;
	@Column(name = "cobrado")
	private Integer cobrado;
	@ManyToOne
	@JoinColumn(name = "cliente")
	private Cliente cliente;
	@OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<Pedido> pedidos;

	public Venta() {
	}


	public Venta(Cliente cliente, Date fecha) {
		super();
		this.fecha = fecha;
		this.cliente = cliente;
		this.setCobrado(0);
	}

	//usado en el rest
	public Venta(Integer idCliente, Date fecha) {
		super();
		this.fecha = fecha;
		this.cliente = new Cliente(idCliente, null);
		this.setCobrado(0);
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

	public String getDia() {
		return new SimpleDateFormat("EEEE dd 'de' MMMM").format(fecha);
	}

	public Integer getCobrado() {
		return cobrado;
	}

	public void setCobrado(Integer cobrado) {
		this.cobrado = cobrado;
	}

	public void registrarPago() {
		this.cobrado = 1;
	}
	
	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public void setPedidos(List<Pedido> pedidos) {
		this.pedidos = pedidos;
	}

	public List<Pedido> getPedidos() {
		return pedidos;
	}

	public float getMonto(){
		float monto = 0;
		for (Pedido pedido:pedidos){
			monto += pedido.getMonto();
		}
		return monto;
	}

	@Override
	public String toString() {
		return "Venta{" +
				"id=" + id +
				", fecha=" + fecha +
				", cobrado=" + cobrado +
				", cliente=" + cliente +
				", pedidos=" + pedidos +
				'}';
	}
}
