package com.produccion.clases.entidades;

import jakarta.persistence.*;

@Entity
@Table(name="aplicacion")
public class PlantacionInsumo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	private Integer idplantacion;
	@ManyToOne
	@JoinColumn(name = "idinsumo")
	private Insumo insumo;

	public PlantacionInsumo() {}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Insumo getInsumo() {
		return insumo;
	}

	public void setInsumo(Insumo insumo) {
		this.insumo = insumo;
	}

	public Integer getIdplantacion() {
		return idplantacion;
	}

	public void setIdplantacion(Integer idplantacion) {
		this.idplantacion = idplantacion;
	}

	@Override
	public String toString() {
		return "PlantacionInsumo{" +
				"id=" + id +
				", idplantacion=" + idplantacion +
				", insumo=" + insumo +
				'}';
	}
}
