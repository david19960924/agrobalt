package com.produccion.clases.dao;

import java.util.List;

import com.produccion.clases.entidades.Plantacion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;


import com.produccion.clases.util.Dato;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


@Repository
public class PlantacionConsultas {
	@PersistenceContext
	private EntityManager entityManager;

	//consultas
	public List<Plantacion> obtenerPlantacionesPorTipoDeCultivo(int idcultivo, List<Integer> estados) {

		String stringquery = "SELECT p FROM  Plantacion p where p.cultivo=" + idcultivo;

		if(!estados.isEmpty() & estados != null) {
			stringquery += " and (";
			
			for (Integer integer : estados) {
				stringquery += " p.estado=" + integer + " or";
			}

			stringquery = stringquery.substring(0, stringquery.length() - 3) + ")";
		}
		
		List<Plantacion> plantaciones = entityManager.createQuery(stringquery, Plantacion.class).getResultList();

		return plantaciones;
	}

	public List<Plantacion> obtenerTodasLasPlantaciones() {

		String strquery = "SELECT p FROM  Plantacion p where p.estado < 2 order by p.estado";

		List<Plantacion> plantaciones = entityManager.createQuery(strquery, Plantacion.class).getResultList();

		return plantaciones;
	}

	public List<Plantacion> obtenerPlantacionesRetiradas(int posicion, int maxResults){

		String strquery = "SELECT p FROM  Plantacion p where p.estado > 1 " +
						  "order by p.fechaplantacion desc";
		Query query = entityManager.createQuery(strquery, Plantacion.class);
		query.setMaxResults(maxResults);
		query.setFirstResult(posicion);
		return query.getResultList();
	}

	public List<Plantacion> obtenerPlantacionesRetiradasByCultivo(int pagina, int idTipoCultivo){
		String strquery = "SELECT p FROM  Plantacion p " +
				"join p.cultivo c where p.estado > 1 and c.id = :id " +
				"order by p.fechaplantacion desc";
		Query query = entityManager.createQuery(strquery, Plantacion.class);
		query.setParameter("id", idTipoCultivo);
		query.setMaxResults(20);
		query.setFirstResult(pagina * 20);
		return query.getResultList();
	}

	public List<Dato> getCanterosPorPlantacionesActivas(){
		String hql = "SELECT new com.produccion.clases.util.DatoIntegerToFloat(c.nombre, p.surcos) " +
				"FROM Plantacion p JOIN p.cultivo c WHERE p.estado = 0 or p.estado = 1 order by p.surcos desc";

		Query query = entityManager.createQuery(hql, Dato.class);
		List<Dato> datos = query.getResultList();

		return datos;
	}

	public List<Plantacion> getAllPlantacionesEnProduccion(){
		String strquery = "SELECT p FROM  Plantacion p where p.estado = 1 ";
		Query query = entityManager.createQuery(strquery, Plantacion.class);
		return query.getResultList();
	}

	public List<Plantacion> getAllPlantacionesEnPlantacion(){
		String strquery = "SELECT p FROM  Plantacion p where p.estado = 0 ";
		Query query = entityManager.createQuery(strquery, Plantacion.class);
		return query.getResultList();
	}
}
