package com.produccion.clases.entidades;


import jakarta.persistence.*;


@Entity
@Table(name="cultivo")
public class Cultivo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "id", unique = true)
	private Integer id;
	@Column(name="nombre")
	private String nombre;
	

	
	public Cultivo() {}
	
	

	public Cultivo(Integer id, String nombre) {
		super();
		this.id = id;
		this.nombre = nombre;
	}



	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
	@Override
	public String toString() {
		return "Cultivo [id=" + id + ", nombre=" + nombre + "]";
	}

	public String toStringCombox() {
		return id + " - " + nombre;
	}


}
