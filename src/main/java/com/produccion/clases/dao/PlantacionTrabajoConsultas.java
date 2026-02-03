package com.produccion.clases.dao;

import com.produccion.clases.entidades.PlantacionTrabajo;
import com.produccion.clases.util.Dato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class PlantacionTrabajoConsultas {
    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public void eliminarTrabajoPlantacionByIdTrabajo(int idTrabajo){
        String hql = "DELETE FROM PlantacionTrabajo p WHERE p.trabajo.id = :id";
        Query query = entityManager.createQuery(hql);
        query.setParameter("id", idTrabajo);
        int filasAfectadas = query.executeUpdate();
        System.out.println("filas afectadas:" + filasAfectadas);
    }

    @Transactional
    public void elimininarTrabajoPlantacionByIdPlantacion(Integer idPlantacion){
        String hql = "DELETE FROM PlantacionTrabajo p WHERE p.idplantacion = :id";
        Query query = entityManager.createQuery(hql);
        query.setParameter("id", idPlantacion);
        int filasAfectadas = query.executeUpdate();
        System.out.println("filas afectadas:" + filasAfectadas);
    }

    public List<PlantacionTrabajo> getTrabajosByPlantacion(int idplantacion) {

        Query query = entityManager.createQuery(
                "SELECT p FROM PlantacionTrabajo p WHERE p.idplantacion=:key", PlantacionTrabajo.class);
        query.setParameter("key", idplantacion);

        return query.getResultList();
    }

    public List<Dato> getGraficoTrabajoByPlantacion(int id){
        String hql = "select new com.produccion.clases.util.DatoDoubleToFloat(p.trabajo.tipoDeTrabajo.nombre, sum(p.trabajo.minutos)) " +
                "FROM PlantacionTrabajo p " +
                "WHERE p.idplantacion = :id " +
                "GROUP BY p.trabajo " +
                "ORDER BY sum(p.trabajo.minutos) DESC";
        Query query = entityManager.createQuery(hql, Dato.class);
        query.setParameter("id", id);
        return query.getResultList();
    }
}
