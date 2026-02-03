package com.produccion.clases.entidades;



import jakarta.persistence.*;


@Entity
@Table(name="cuadro")
public class Cuadro {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;

	@Column(name="metros")
	private Integer metros;
	
	
	public Cuadro() {
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public Integer getMetros() {
		return metros;
	}


	public void setMetros(Integer metros) {
		this.metros = metros;
	}

	

	@Override
	public String toString() {
		return "Cuadro [id=" + id + ", metros=" + metros
				+ "]";
	}


	
}
