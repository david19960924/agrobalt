package com.produccion.clases.clases.testUnitario;

import java.util.List;

import com.produccion.clases.dao.Repository.TipoDeInsumoRepository;
import com.produccion.clases.entidades.TipoDeInsumo;
import com.produccion.clases.util.Dato;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.produccion.clases.dao.InsumoConsultas;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TestInsumos {
	@Autowired
    InsumoConsultas indao;
	@Autowired
	TipoDeInsumoRepository repository;

	@Test
	void verInsumos() {

		List<Object []> inventarios = indao.getCostosAgrupadosPorInsumoByYearAndMonth(2022,12);
		assertThat(inventarios).isNotNull();
		for (Object[] iv :
				inventarios) {
			System.out.println(iv[0] + " cantidad:" + iv[1] + " total:" + iv[2]);
		}
	}

	@Test
	void verTipoDeInsumos(){
		List<TipoDeInsumo> tipoDeInsumos = repository.findAllByOrderByNombre();

		Assertions.assertFalse(tipoDeInsumos.isEmpty());
		for (TipoDeInsumo i: tipoDeInsumos){
			System.out.println(i.toString());
		}
	}

	@Test
	void verCostosPorInsumo(){
		List<Dato> datos = indao.getCostosMensualesPorTodosLosInsumosByYear(2023);

		Assertions.assertFalse(datos.isEmpty());
		for (Dato dato: datos){
			System.out.println(dato.toString());
		}

		List<Object []> insumos = indao.getCostosAgrupadosPorInsumobyYear(2023, 20);
		System.out.println(insumos.size());
	}


}
