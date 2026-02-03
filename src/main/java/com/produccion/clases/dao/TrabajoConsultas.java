package com.produccion.clases.dao;

import java.util.List;

import com.produccion.clases.entidades.Trabajo;
import jakarta.persistence.*;

import com.produccion.clases.util.Dato;
import org.springframework.stereotype.Repository;

@Repository
public class TrabajoConsultas {
	@PersistenceContext
    private EntityManager entityManager;


    public List<Trabajo> obtenerTodosLosTrabajos(){
        return entityManager.createQuery("SELECT e FROM Trabajo e", Trabajo.class).getResultList();
    }


    public List<Trabajo> obetnerTrabajosByPag(int maxResults, int pag){
        Query query = entityManager.createQuery("SELECT e FROM Trabajo e order by e.fecha desc", Trabajo.class);
        query.setMaxResults(maxResults);
        query.setFirstResult(pag);

        return query.getResultList();
    }

    public List<Dato> getTiempoPorTrabajoByAño(int año){
        String hql = "SELECT new com.produccion.clases.util.DatoDoubleToFloat( t.nombre, sum(a.minutos)) " +
                "FROM Trabajo a JOIN a.tipoDeTrabajo t " +
                "WHERE YEAR(a.fecha) =:año group by t.id order by sum(a.minutos) desc";

        Query q = entityManager.createQuery(hql, Dato.class);
		q.setParameter("año", año);
    	q.setMaxResults(20);

		return q.getResultList();
    }

    public List<Dato> getTiempoPorTrabajoByMes(int mes, int año){
        String strquery = "SELECT new com.produccion.clases.util.DatoDoubleToFloat( t.nombre, sum(a.minutos)) " +
                "FROM Trabajo a JOIN a.tipoDeTrabajo t WHERE MONTH(a.fecha) =:mes AND YEAR(a.fecha) =:año " +
                "group by t.id order by sum(a.minutos) desc";

        Query q = entityManager.createQuery(strquery, Dato.class);
        q.setParameter("año", año);
        q.setParameter("mes",mes);
        q.setMaxResults(20);
        List<Dato> datos = q.getResultList();

        return datos;
    }

    public List<Dato> getTiempoPorSemana(int año){
        String strquery = "SELECT new com.produccion.clases.util." +
                "DatoDoubleToFloat( concat(week(a.fecha), ' ', monthname(a.fecha)), sum(a.minutos)) " +
                "FROM Trabajo a where year(a.fecha) =: año " +
                "group by week(a.fecha) order by week(a.fecha) desc";

        Query q = entityManager.createQuery(strquery, Dato.class);
        q.setParameter("año", año);

        q.setMaxResults(40);
        List<Dato> datos = q.getResultList();

        return datos;
    }

}
