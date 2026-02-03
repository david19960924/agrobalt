package com.produccion.clases.dao;

import com.produccion.clases.util.BalanceAnual;
import com.produccion.clases.util.BalanceMensual;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.hibernate.transform.ResultTransformer;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class BalancesAndConsultas {
    @PersistenceContext
    private EntityManager entityManager;

    public List<BalanceMensual> getBalancesByAño(int año) {
        String strquery = """
                    SELECT m.num AS mes,
                    COALESCE(SUM(p.precio * p.cantidad), 0) AS ingreso, COALESCE(costos.costo, 0) AS costo
                FROM
                    (SELECT 1 AS num UNION
                     SELECT 2 AS num UNION
                     SELECT 3 AS num UNION
                     SELECT 4 AS num UNION
                     SELECT 5 AS num UNION
                     SELECT 6 AS num UNION
                     SELECT 7 AS num UNION
                     SELECT 8 AS num UNION
                     SELECT 9 AS num UNION
                     SELECT 10 AS num UNION
                     SELECT 11 AS num UNION
                     SELECT 12 AS num) AS m
                LEFT JOIN
                    (SELECT * FROM venta WHERE cobrado = 1 AND YEAR(fecha) = :año) AS v
                    ON MONTH(v.fecha) = m.num
                LEFT JOIN
                    pedido AS p
                    ON v.id = p.idventa
                    LEFT JOIN(
                        SELECT sum(ins.preciounitario * ins.cantidad) as costo, ins.fecha as dato
                        from inventario as ins where YEAR(ins.fecha) = :año
                    GROUP by MONTH(ins.fecha))
                        as costos on MONTH(costos.dato) = m.num
                GROUP BY
                    m.num
                ORDER BY
                    m.num""";


        Query query = entityManager.createNativeQuery(strquery);

        query.setParameter("año", año);

        query.unwrap(org.hibernate.query.Query.class).setResultTransformer(new ResultTransformer() {
            @Override
            public Object transformTuple(Object[] tuple, String[] aliases) {
                //return new DatosEstadistico(String.valueOf(tuple[0]), Float.parseFloat(String.valueOf(tuple[1])));
                return new BalanceMensual(Float.parseFloat(String.valueOf(tuple[1])),
                        Float.parseFloat(String.valueOf(tuple[2])), Integer.parseInt(String.valueOf(tuple[0])), año);
            }

            @Override
            public List transformList(List collection) {
                return collection;
            }
        });

        return query.getResultList();
    }
    public List<BalanceAnual> getBalances(){
        String strquery = """
                SELECT ingresos.año, ingresos.ingreso, costos.costo
                     from
                     (SELECT year(v.fecha) as año, SUM(p.cantidad * p.precio) as ingreso
                     FROM venta as v
                     inner join pedido as p on p.idventa = v.id
                     GROUP BY year(v.fecha)) as ingresos
                     inner JOIN
                     (SELECT year(i.fecha) as año, sum(i.cantidad * i.preciounitario) as costo
                     from inventario as i
                     GROUP by year(i.fecha)) as costos ON costos.año = ingresos.año""";


        Query query = entityManager.createNativeQuery(strquery);

        query.unwrap(org.hibernate.query.Query.class).setResultTransformer(new ResultTransformer() {
            @Override
            public Object transformTuple(Object[] tuple, String[] aliases) {
                return new BalanceAnual(Float.parseFloat(String.valueOf(tuple[1])),
                        Float.parseFloat(String.valueOf(tuple[2])), Integer.parseInt(String.valueOf(tuple[0])));
            }

            @Override
            public List transformList(List collection) {
                return collection;
            }
        });

        return query.getResultList();
    }

}
