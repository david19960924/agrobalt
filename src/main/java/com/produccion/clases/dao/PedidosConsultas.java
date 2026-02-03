package com.produccion.clases.dao;

import com.produccion.clases.entidades.*;
import com.produccion.clases.util.Dato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.hibernate.transform.ResultTransformer;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
public class PedidosConsultas {
    @PersistenceContext
    private EntityManager entityManager;


    @Transactional
    public void eliminarPedido(int idpedido){
        String strquery = "delete from Pedido p where p.id =: idpedido";
        Query query = entityManager.createQuery(strquery);
        query.setParameter("idpedido", idpedido);
        query.executeUpdate();
    }

    public List<Pedido> getPedidosByVenta(int idventa){
        String str_query = "select p from Pedido p where p.venta.id =: id";
        Query query = entityManager.createQuery(str_query, Pedido.class);
        query.setParameter("id", idventa);
        return query.getResultList();
    }

    public List<Pedido> getPedidosGroupNobreProductoByVenta(int idventa){
        String str_query = "select new com.produccion.clases.entidades.Pedido( sum(p.cantidad), p.venta, p.producto, p.lote, p.precio ) " +
                "from Pedido p where p.venta.id =: id group by p.producto.nombre_gondola";
        Query query = entityManager.createQuery(str_query, Pedido.class);
        query.setParameter("id", idventa);

        return query.getResultList();
    }

    @Transactional
    public int deletePedidosByVenta(int idventa){
        String str_query = "delete from Pedido p where p.venta.id = :id";
        Query query = entityManager.createQuery(str_query);
        query.setParameter("id", idventa);
        return query.executeUpdate();
    }

    public List<Pedido> getPedidosByPlantacion(int idplantacion) {
        Query query = entityManager.createQuery("SELECT p FROM Pedido p WHERE p.lote = :key", Pedido.class);
        query.setParameter("key", idplantacion);

        return query.getResultList();
    }

    public List<Object []> getTotalProductosByPlantacion(int idplantacion){
        String str_query = "SELECT p.producto.nombre, sum(p.cantidad), sum(p.cantidad * p.precio) " +
                "FROM Pedido p WHERE p.lote = :key GROUP BY p.producto.id";
        Query query = entityManager.createQuery(str_query);
        query.setParameter("key", idplantacion);

        return query.getResultList();
    }

    public List<Dato> getPedidosPorPlantaciones() {
        String strquery = "SELECT new com.produccion.clases.util.DatoDoubleToFloat( CONCAT(pl.id, ' ' ,pl.cultivo.nombre)," +
                " (SUM(p.cantidad * p.precio)/((pl.surcos * c.metros)/100.0))) " +
                "FROM Pedido p JOIN Plantacion pl ON p.lote = pl.id JOIN Cuadro c ON pl.cuadro = c.id " +
                "group by p.lote ORDER BY (SUM(p.cantidad * p.precio)/((pl.surcos * c.metros)/100.0)) DESC";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setMaxResults(20);
        return query.getResultList();

    }

    public List<Dato> getProductosPorCanteroEstandarPorPlantaciones() {
        //canteros de 100m = (p.surcos * c.metros)/100.0
        String strquery = "SELECT new com.produccion.clases.util.Dato( CONCAT(pl.id, ' ',pl.cultivo.nombre), " +
                "(SUM(p.cantidad)/((pl.surcos * c.metros)/100.0))) " +
                "FROM Pedido p JOIN Plantacion pl ON p.lote = pl.id JOIN Cuadro c ON pl.cuadro = c.id " +
                "group by p.lote ORDER BY (SUM(p.cantidad)/((pl.surcos * c.metros)/100.0)) DESC";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setMaxResults(20);

        return query.getResultList();
    }

    public List<Dato> getPedidosPorProductos(){
        String strquery = "SELECT new com.produccion.clases.util.DatoLongToFloat( pr.nombre,SUM(p.cantidad))" +
                " FROM Pedido p JOIN p.producto pr GROUP BY pr.id ORDER BY SUM(p.cantidad) desc";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setMaxResults(16);
        return  query.getResultList();
    }

    public List<Dato> getIngresosPorProductos(int maxResults){
        String strquery = "SELECT new com.produccion.clases.util.DatoDoubleToFloat( pr.nombre,SUM(p.cantidad * p.precio))" +
                " FROM Pedido p JOIN p.producto pr GROUP BY pr.id ORDER BY SUM(p.cantidad * p.precio) desc";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setMaxResults(maxResults);
        return  query.getResultList();
    }



    /*consultas pedido join venta*/
    public List<Dato> obetenerIngresosPorClienteSByMes(int mes, int año){
        String hql = "SELECT new com.produccion.clases.util.DatoDoubleToFloat( c.nombre, SUM(pe.precio * pe.cantidad)) " +
                "FROM Cliente c LEFT JOIN Venta v ON c.id = v.cliente LEFT JOIN Pedido pe ON v.id =  pe.venta"
                + "		 WHERE v.cobrado = 1 AND year(v.fecha) =:año AND month(v.fecha) =: mes " +
                "GROUP BY c.id order by SUM(pe.precio * pe.cantidad) desc";
        Query query = entityManager.createQuery(hql);
        query.setParameter("año", año);
        query.setParameter("mes", mes);
        List<Dato> datos = query.getResultList();

        return datos;
    }

    public List<Dato> obtenerIngresosMensualesByAño(int año) {

        Query query = entityManager.createNativeQuery("SELECT m.num AS label, COALESCE(SUM(p.precio * p.cantidad),0) as valor \r\n"
                + "				FROM (SELECT 1 AS num UNION  \r\n" + "				SELECT 2 AS num UNION \r\n"
                + "				SELECT 3 AS num UNION \r\n" + "				SELECT 4 AS num UNION \r\n"
                + "				SELECT 5 AS num UNION \r\n" + "				SELECT 6 AS num UNION \r\n"
                + "				SELECT 7 AS num UNION \r\n" + "				SELECT 8 AS num UNION \r\n"
                + "				SELECT 9 AS num UNION \r\n" + "				SELECT 10 AS num UNION \r\n"
                + "				SELECT 11 AS num UNION \r\n" + "				SELECT 12 AS num) AS m \r\n"
                + "				LEFT JOIN (SELECT * FROM venta WHERE cobrado = 1 AND YEAR(fecha) = :año) AS v ON MONTH(v.fecha) = m.num \r\n"
                + "				left JOIN pedido AS p ON v.id = p.idventa \r\n" + "				GROUP BY m.num \r\n"
                + "				ORDER BY m.num;");

        query.setParameter("año", año);
        query.unwrap(org.hibernate.query.Query.class).setResultTransformer(new ResultTransformer() {
            @Override
            public Object transformTuple(Object[] tuple, String[] aliases) {
                return new Dato(String.valueOf(tuple[0]), Float.parseFloat(String.valueOf(tuple[1])));
            }

            @Override
            public List transformList(List collection) {
                return collection;
            }
        });

        List<Dato> datos = query.getResultList();

        return datos;
    }

    public List<Dato> getPreciosPromedioPorSemanaByPlantacion(int idplantacion){

        String strquery = "SELECT new com.produccion.clases.util." +
                "DatoDoubleToFloat(concat(monthname(venta.fecha), ' ', " +
                "year(venta.fecha)),(SUM(p.precio * p.cantidad)/sum(p.cantidad)))" +
                " FROM Pedido p " +
                " where p.lote =: idplantacion and p.venta.cobrado = 1" +
                " GROUP BY week(p.venta.fecha) ORDER by p.venta.fecha";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setParameter("idplantacion", idplantacion);

        return  query.getResultList();
    }

    public List<Dato> getIngresosPorSemanaByPlantacion(int idplantacion){
        //original
        String strquery = "SELECT new com.produccion.clases.util." +
                "DatoDoubleToFloat(concat(monthname(venta.fecha), ' ', year(venta.fecha)),SUM(p.cantidad * p.precio))" +
                " FROM Pedido p " +
                " where p.lote =: idplantacion and p.venta.cobrado = 1" +
                " GROUP BY week(p.venta.fecha) ORDER by p.venta.fecha";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setParameter("idplantacion", idplantacion);

        return  query.getResultList();
    }

    public List<Object []> getPedidosPorProductoByMes(int año, int mes){

        String strquery = "select p.producto.nombre, sum(p.cantidad), sum(p.precio * p.cantidad) " +
                "from Pedido p " +
                "where year(venta.fecha) =: año and month(venta.fecha) =: mes " +
                "group by p.producto order by sum(p.precio * p.cantidad)  desc";

        Query query = entityManager.createQuery(strquery);

        query.setParameter("año", año);
        query.setParameter("mes", mes);

        return query.getResultList();
    }

    public List<Dato> getProduccionPorSemanasByPlantacion(int idplantacion){
        //original
        String strquery = "SELECT new com.produccion.clases.util." +
                "DatoLongToFloat(concat(monthname(venta.fecha), ' ', year(venta.fecha)),SUM(p.cantidad))" +
                " FROM Pedido p " +
                " where p.lote =: idplantacion" +
                " GROUP BY week(venta.fecha) ORDER by venta.fecha";

        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setParameter("idplantacion", idplantacion);

        return  query.getResultList();
    }

    public List<Dato> getProductosPorMesesByAño
            (int año){
        String strquery = """
                SELECT new com.produccion.clases.util.DatoConFecha( m.num, COALESCE(total, 0))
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
                left join (select month(v.fecha) as data, sum(p.cantidad) as total
                 from Pedido p join p.venta v
                where year(v.fecha) = :año
                group by month(v.fecha)) as t on t.data = m.num
                """;
        Query query = entityManager.createQuery(strquery, Dato.class);
        query.setParameter("año", año);
        return query.getResultList();
    }
}
