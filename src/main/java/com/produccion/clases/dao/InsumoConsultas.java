package com.produccion.clases.dao;

import java.util.List;

import com.produccion.clases.entidades.Insumo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import org.hibernate.transform.ResultTransformer;

import com.produccion.clases.util.Dato;
import org.springframework.stereotype.Repository;


@Repository
public class InsumoConsultas {
	@PersistenceContext
	private EntityManager entityManager;

	public List<Insumo> obetenerInsumosPaginadosByFechaDesc(int pagina, int maxResults){
		Query query = entityManager.createQuery("SELECT e FROM Insumo e ORDER BY e.fecha DESC", Insumo.class);
		query.setFirstResult(pagina);
		query.setMaxResults(maxResults);
		return query.getResultList();
	}

	public List<Dato> getCostosAgrupadosPorInsumos(int limit){
		String strquery = """
                select new com.produccion.clases.util.DatoDoubleToFloat(t.nombre, sum(i.cantidad * i.preciounitario))
                from Insumo i join i.insumo as t
                group by i.insumo order by sum(i.cantidad * i.preciounitario) desc
                """;
		Query query = entityManager.createQuery(strquery, Dato.class);
		query.setMaxResults(limit);
		return query.getResultList();
	}

	public List<Object []> getCostosAgrupadosPorInsumobyYear(int año, int maxresults){
		String hql = "SELECT io.nombre, sum(i.cantidad), sum(i.preciounitario * i.cantidad) " +
				" FROM Insumo i "
				+ "	 JOIN i.insumo io "
				+ " where year(i.fecha) =:año"
				+ "	group by i.insumo.id order by sum(i.preciounitario * i.cantidad) desc";
		Query query = entityManager.createQuery(hql);
		
		query.setParameter("año", año);
		query.setMaxResults(maxresults);

		return query.getResultList();
	}

	public List<Object []> getCostosAgrupadosPorInsumoByYearAndMonth(int año, int mes) {

		String stquery = "select iv.insumo.nombre, sum(iv.cantidad), sum(iv.preciounitario * iv.cantidad) " +
				"from Insumo iv where year(iv.fecha) =: año and month(iv.fecha) =: mes " +
				"group by iv.insumo order by sum(iv.preciounitario * iv.cantidad)  desc";

		Query query = entityManager.createQuery(stquery);
		query.setParameter("año", año);
		query.setParameter("mes", mes);

		List<Object []> inventarios = query.getResultList();

		return inventarios;
	}

	public List<Dato> getCostosMensualesPorTodosLosInsumosByYear(int año){

		Query query = entityManager.createNativeQuery("SELECT \r\n"
				+ "    m.num AS label, COALESCE(SUM(c.cantidad * c.preciounitario), 0) AS valor\r\n"
				+ "FROM\r\n"
				+ "    (SELECT 1 AS num UNION \r\n"
				+ "    SELECT 2 AS num UNION \r\n"
				+ "    SELECT 3 AS num UNION \r\n"
				+ "    SELECT 4 AS num UNION \r\n"
				+ "    SELECT 5 AS num UNION \r\n"
				+ "    SELECT 6 AS num UNION \r\n"
				+ "    SELECT 7 AS num UNION \r\n"
				+ "    SELECT 8 AS num UNION \r\n"
				+ "    SELECT 9 AS num UNION \r\n"
				+ "    SELECT 10 AS num UNION \r\n"
				+ "    SELECT 11 AS num UNION \r\n"
				+ "    SELECT 12 AS num) AS m\r\n"
				+ "	LEFT JOIN (SELECT * FROM inventario WHERE YEAR(fecha) = :año) AS c ON MONTH(c.fecha) = m.num\r\n"
				+ "    GROUP BY m.num;");
		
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

}
