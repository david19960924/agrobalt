package com.produccion.clases.entidades;



import java.util.Date;

import jakarta.persistence.*;


@Entity
@Table(name="actividad")
public class Trabajo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	private Float minutos;
	private Float pagohora;
	private Date fecha;
	@ManyToOne
	@JoinColumn(name = "idactividad")
	private TipoDeTrabajo tipoDeTrabajo;
	@ManyToOne
	@JoinColumn(name = "idempleado")
	private Empleado empleado;
	
	
	public Trabajo() {}

	public Trabajo(TipoDeTrabajo idactividad, Float minutos, Date fecha) {
		super();
		this.tipoDeTrabajo = idactividad;
		this.minutos = minutos;
		this.fecha = fecha;
	}

	public Trabajo(Integer idactividad, Float minutos, Date fecha) {
		super();
		this.tipoDeTrabajo = new TipoDeTrabajo();
		this.tipoDeTrabajo.setId(idactividad);
		this.minutos = minutos;
		this.fecha = fecha;
	}

	public Trabajo(Integer idactividad, Float minutos, Date fecha, Integer idEmpleado, Float pagohora) {
		super();
		this.tipoDeTrabajo = new TipoDeTrabajo();
		this.tipoDeTrabajo.setId(idactividad);
		this.minutos = minutos;
		this.fecha = fecha;
		this.pagohora = pagohora;
		this.empleado = new Empleado();
		this.empleado.setId(idEmpleado);
	}
	
	public Trabajo(int id, TipoDeTrabajo idactividad, Float minutos, Date fecha) {
		super();
		this.id = id;
		this.tipoDeTrabajo = idactividad;
		this.minutos = minutos;
		this.fecha = fecha;
	}

	public void registrarTrabajoLocal(Integer idactividad, Float minutos, Date fecha){
		this.tipoDeTrabajo = new TipoDeTrabajo();
		this.tipoDeTrabajo.setId(idactividad);
		this.minutos = minutos;
		this.fecha = fecha;
		this.pagohora = (float) 0;
		this.empleado = new Empleado();
		this.empleado.setId(5);
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Float getMinutos() {
		return minutos;
	}

	public void setMinutos(Float minutos) {
		this.minutos = minutos;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public TipoDeTrabajo getTipoDeTrabajo() {
		return tipoDeTrabajo;
	}

	public void setTipoDeTrabajo(TipoDeTrabajo tipoDeTrabajo) {
		this.tipoDeTrabajo = tipoDeTrabajo;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	public Float getPagohora() {
		return pagohora;
	}

	public void setPagohora(Float pagohora) {
		this.pagohora = pagohora;
	}

	@Override
	public String toString() {
		return "Trabajo{" +
				"id=" + id +
				", minutos=" + minutos +
				", pagohora=" + pagohora +
				", fecha=" + fecha +
				", tipoDeTrabajo=" + tipoDeTrabajo +
				", empleado=" + empleado +
				'}';
	}
}
