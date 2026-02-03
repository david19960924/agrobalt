package com.produccion.clases.dao;

import com.produccion.clases.entidades.PlantacionInsumo;
import com.produccion.clases.util.Dato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class PlantacionInsumoConsultas {
    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public void deletePlantacionInsumoByIdInsumo(int id) {
        String hql = "DELETE FROM PlantacionInsumo p WHERE p.insumo.id = :id";
        Query query = entityManager.createQuery(hql);
        query.setParameter("id", id);
        int filasAfectadas = query.executeUpdate();
        System.out.println("filas afectadas:" + filasAfectadas);
    }

    @Transactional
    public void deletePlantacionmInsumoByIdPlantacion(Integer idPlantacion){
        String hql = "DELETE FROM PlantacionInsumo p WHERE p.idplantacion = :id";
        Query query = entityManager.createQuery(hql);
        query.setParameter("id", idPlantacion);
        int filasAfectadas = query.executeUpdate();
        System.out.println("filas afectadas:" + filasAfectadas);
    }

    //consultas
    public List<PlantacionInsumo> getInsumosByPlantacion(int idplantacion) {

        Query query = entityManager.createQuery(
                "SELECT p FROM PlantacionInsumo p WHERE p.idplantacion=:key",
                PlantacionInsumo.class);
        query.setParameter("key", idplantacion);

        return query.getResultList();
    }

    public List<Dato> getCostosEnInsumosByPlantacion(int idPlantacion) {
        String hql = """
                select new com.produccion.clases.util.DatoDoubleToFloat(p.insumo.insumo.nombre,
                 sum( p.insumo.cantidad * p.insumo.preciounitario)) 
                 FROM PlantacionInsumo p
                WHERE p.idplantacion=:id 
                group by p.insumo 
                order by sum( p.insumo.cantidad * p.insumo.preciounitario) desc""";
        Query query = entityManager.createQuery(hql, Dato.class);
        query.setParameter("id", idPlantacion);
        return query.getResultList();
    }

}
