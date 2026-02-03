package com.produccion.clases.entidades;

import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="plantacion")
public class Plantacion {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name = "canteros")
	private Integer surcos;
	@Column(name = "cuadro")
	private Integer cuadro;
	@Column(name = "estado")
	private Integer estado;
	@Column(name="fechaplantacion")
	private Date fechaplantacion;
	@ManyToOne
	@JoinColumn(name = "cultivo")
	private Cultivo cultivo;

	private static final String [] etapas = new String[]{"Plantado","Produccion","Finalizado"};
	
	public Plantacion() {}

	public Plantacion(Cultivo cultivo, Integer surcos,Integer cuadro, Date fechaPlantacion) {
		this.surcos = surcos;
		this.cuadro = cuadro;
		this.estado = 0;
		this.cultivo = cultivo;
		this.fechaplantacion = fechaPlantacion;
	}

	public Plantacion(Integer idCultivo, Integer surcos,Integer cuadro, Date fechaPlantacion) {
		this.surcos = surcos;
		this.cuadro = cuadro;
		this.estado = 0;
		this.cultivo = new Cultivo();
		this.cultivo.setId(idCultivo);
		this.fechaplantacion = fechaPlantacion;
	}

	public void iniciar(){
		this.estado = 0;
	}

	public void producir() {
		this.estado = 1;
	}

	public void finaLizarProduccion() {
		this.estado = 2;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Cultivo getCultivo() {
		return cultivo;
	}

	public void setCultivo(Cultivo cultivo) {
		this.cultivo = cultivo;
	}

	public Integer getSurcos() {
		return surcos;
	}

	public void setSurcos(Integer surcos) {
		this.surcos = surcos;
	}

	public Integer getCuadro() {
		return cuadro;
	}

	public void setCuadro(Integer cuadro) {
		this.cuadro = cuadro;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public Date getFechaplantacion() {
		return fechaplantacion;
	}

	public void setFechaplantacion(Date fechaplantacion) {
		this.fechaplantacion = fechaplantacion;
	}

	public String getNombreEstado() {
		return etapas[this.estado];
	}

	@Override
	public String toString() {
		return "Plantacion [id=" + id + ", surcos=" + surcos + ", cuadro=" + cuadro
				+ ", estado=" + estado + ", fechaplantacion=" + fechaplantacion + ", cultivo=" + cultivo + "]";
	}


}
