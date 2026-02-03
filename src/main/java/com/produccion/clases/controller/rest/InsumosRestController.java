package com.produccion.clases.controller.rest;

import java.util.List;

import com.produccion.clases.dao.Repository.InsumoRepository;
import com.produccion.clases.dao.InsumoConsultas;
import com.produccion.clases.dao.PlantacionInsumoConsultas;
import com.produccion.clases.entidades.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.produccion.clases.util.Dato;
import com.produccion.clases.util.formularios.FormRegistrarInsumo;

@RestController
@RequestMapping("/rest/insumos")
public class InsumosRestController {
	@Autowired
	private InsumoConsultas insumodao;
	@Autowired
	private PlantacionInsumoConsultas plantacionInsumoDao;
	@Autowired
	private InsumoRepository insumoRepository;

	@PostMapping("/registrar")
	public ResponseEntity<String> agregarInsumo(@RequestBody FormRegistrarInsumo formRegistrarInsumo) {

		Insumo insumo = formRegistrarInsumo.getNewInsumo();

		insumoRepository.save(insumo);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/actualizar")
	public ResponseEntity<String> actualizarInsumo(@RequestBody FormRegistrarInsumo formInsumo){
		Insumo insumo = formInsumo.getNewInsumo();
		insumoRepository.save(insumo);
		System.out.println(insumo.toString());
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/eliminar/{id}")
	public ResponseEntity<String> eliminarInsumo(@PathVariable int id){

		plantacionInsumoDao.deletePlantacionInsumoByIdInsumo(id);
		insumoRepository.deleteById(id);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/listar")
	public List<?> obtenerInsumos(@RequestParam int maxresults, @RequestParam int posicion){
		 return insumodao.obetenerInsumosPaginadosByFechaDesc((posicion - 1) * maxresults, maxresults);
	}

	@GetMapping("/costos/{año}")
	public List<Dato> obtenerCostosMensuales(@PathVariable int año){
		return insumodao.getCostosMensualesPorTodosLosInsumosByYear(año);
	}
	
	@GetMapping("/costosporinsumoaño")
	public List<Object []> getCostosPorInsumobyYear(@RequestParam int año){
		return insumodao.getCostosAgrupadosPorInsumobyYear(año, 15);
	}
	
	@GetMapping("/costosporinsumoañoymes")
	public List<Object[]> getCostosAcumulados(@RequestParam int año, @RequestParam int mes){
		return this.insumodao.getCostosAgrupadosPorInsumoByYearAndMonth(año, mes);
	}

	@GetMapping("/gastos")
	public List<Dato> getGastosEnInsumos(){
		return insumodao.getCostosAgrupadosPorInsumos(25);
	}


}
