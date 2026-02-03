package com.produccion.clases.entidades;

import jakarta.persistence.*;

@Entity
@Table(name="trabajo_plantacion")
public class PlantacionTrabajo{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	private Integer idplantacion;
	@ManyToOne
	@JoinColumn(name = "idtrabajo")
	private Trabajo trabajo;

	public PlantacionTrabajo() {}

	public PlantacionTrabajo(Integer idPlantacion, Trabajo trabajo){
		this.idplantacion = idPlantacion;
		this.trabajo = trabajo;
	}

	public PlantacionTrabajo(Integer idPlantacion, Integer idTrabajo){
		this.idplantacion = idPlantacion;
		this.trabajo = new Trabajo();
		this.trabajo.setId(idTrabajo);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Trabajo getTrabajo() {
		return trabajo;
	}

	public void setTrabajo(Trabajo trabajo) {
		this.trabajo = trabajo;
	}

	public int getIdplantacion() {
		return idplantacion;
	}

	public void setIdplantacion(int idplantacion) {
		this.idplantacion = idplantacion;
	}

	@Override
	public String toString() {
		return "PlantacionTrabajo{" +
				"id=" + id +
				", idplantacion=" + idplantacion +
				", trabajo=" + trabajo +
				'}';
	}
}
