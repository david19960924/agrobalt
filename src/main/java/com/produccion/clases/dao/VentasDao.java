package com.produccion.clases.dao;

import com.produccion.clases.entidades.Venta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public class VentasDao {
    @PersistenceContext
    private EntityManager entityManager;

    //consultas
    public List<Venta> getAllVentas(){
        return entityManager.createQuery("SELECT v FROM Venta v", Venta.class).getResultList();
    }

    public List<Venta> getVentasByCliente(int idcliente, int maxresults, int posicion) {

        Query query = entityManager.createQuery("SELECT v FROM Venta v WHERE v.cliente =" + idcliente + " order by v.fecha desc",
                Venta.class);
        query.setFirstResult(posicion);
        query.setMaxResults(maxresults);
        List<Venta> ventas = query.getResultList();

        return ventas;
    }

    public List<Venta> obtenerVentas(int maxresults, int posicion) {
        String strquery = "select v from Venta v order by date(v.fecha) desc";

        Query query = entityManager.createQuery(strquery, Venta.class);
        query.setFirstResult(posicion);
        query.setMaxResults(maxresults);

        List<Venta> ventas = query.getResultList();

        return ventas;
    }

    public List<Venta> getVentasByCliente(int idcliente, Date startDate, Date endDate){
        String strquery = "SELECT v " +
                "FROM Venta v " +
                "WHERE v.cliente.id =: idcliente " +
                "AND (v.fecha >= :fechaInicio AND v.fecha <= :fechaFin)";

        Query query = entityManager.createQuery(strquery, Venta.class);

        query.setParameter("idcliente", idcliente);
        query.setParameter("fechaInicio", startDate);
        query.setParameter("fechaFin", endDate);

        return query.getResultList();
    }

}
