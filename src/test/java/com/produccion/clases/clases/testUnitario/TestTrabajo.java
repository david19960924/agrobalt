package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.Repository.EmpleadoRepository;
import com.produccion.clases.dao.Repository.TiposDeTrabajoRepository;
import com.produccion.clases.dao.TrabajoConsultas;
import com.produccion.clases.entidades.TipoDeTrabajo;
import com.produccion.clases.entidades.Trabajo;
import com.produccion.clases.util.Dato;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TestTrabajo {
	@Autowired
	TiposDeTrabajoRepository repository;
	@Autowired
	TrabajoConsultas trabajoDao;
	@Autowired
	EmpleadoRepository empleadoRepository;

	@Test
	void metodosDeLaClaseTrabajo(){

		List<Dato> datos = trabajoDao.getTiempoPorSemana(2023);
		assertThat(datos).isNotNull();
		datos = trabajoDao.getTiempoPorTrabajoByMes(3,2023);
		assertThat(datos).isNotNull();
		datos = trabajoDao.getTiempoPorTrabajoByAño(2023);
		assertThat(datos).isNotNull();
		List<Trabajo> trabajos = trabajoDao.obetnerTrabajosByPag(12, 0);
		assertThat(trabajos).isNotNull();
	}

	@Test
	void verTiposDeTrabajos() {
		List<TipoDeTrabajo> tiposDeTrabajo = repository.findAllByOrderByNombre();
		assertThat(tiposDeTrabajo).isNotNull();
		for (TipoDeTrabajo trabajo: tiposDeTrabajo){
			System.out.println(trabajo.toString());
		}
	}

	@Test
	void verTrabajos(){
		List<Trabajo> trabajos = trabajoDao.obtenerTodosLosTrabajos();

		for (Trabajo trabajo :  trabajos){
			System.out.println(trabajo.toString());
		}
	}

	/*
	@Test
	void scriptModificarTrabajos(){
		Empleado empleado = empleadoRepository.findById(5).get();
		System.out.println(empleado.toString());

		List<Trabajo> trabajos = trabajoDao.obtenerTodosLosTrabajos();
		Float pagohora = (float) 0;
		for (Trabajo trabajo :  trabajos){
			//trabajo.setEmpleado(empleado);
			trabajo.setPagohora(pagohora);
			trabajoDao.actualizarTrabajo(trabajo);
		}
	}*/
}
