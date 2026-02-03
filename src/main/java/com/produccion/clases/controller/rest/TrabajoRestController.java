package com.produccion.clases.controller.rest;

import java.util.List;

import com.produccion.clases.dao.Repository.PlantacionTrabajoRepository;
import com.produccion.clases.dao.Repository.TrabajoRepository;
import com.produccion.clases.dao.TrabajoConsultas;
import com.produccion.clases.dao.PlantacionTrabajoConsultas;
import com.produccion.clases.entidades.Trabajo;
import com.produccion.clases.entidades.PlantacionTrabajo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.produccion.clases.util.Dato;
import com.produccion.clases.util.formularios.FormRegistrarActividad;

@RestController
@RequestMapping("/rest")
public class TrabajoRestController {
	@Autowired
	private TrabajoConsultas trabajoDao;
	@Autowired
	private PlantacionTrabajoConsultas plantacionTrabajoDao;
	@Autowired
	private TrabajoRepository trabajoRepository;
	@Autowired
	private PlantacionTrabajoRepository plantacionTrabajoRepository;


	@PostMapping("/actividades/registrar")
	public ResponseEntity<String> registrarActividad(@RequestBody FormRegistrarActividad form){

		Trabajo trabajo = new Trabajo(form.getActividad(), (float)form.getTiempo(), form.getFechaDate(),
				form.getIdtrabajador(), (float)form.getPagohora());

		trabajoRepository.save(trabajo);

		if (form.getIdplantacion() != 0){

			PlantacionTrabajo plantacionTrabajo = new PlantacionTrabajo(form.getIdplantacion(), trabajo);
			plantacionTrabajoRepository.save(plantacionTrabajo);

		}

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/actividades/registrarlocal")
	public ResponseEntity<String> registrarActividadLocal(@RequestBody FormRegistrarActividad form){

		Trabajo trabajo = new Trabajo();
		trabajo.registrarTrabajoLocal(form.getActividad(), (float)form.getTiempo(), form.getFechaDate());

		trabajoRepository.save(trabajo);

		if (form.getIdplantacion() != 0){

			PlantacionTrabajo plantacionTrabajo = new PlantacionTrabajo(form.getIdplantacion(), trabajo);
			plantacionTrabajoRepository.save(plantacionTrabajo);

			System.out.println(trabajo.toString());
			System.out.println(plantacionTrabajo.toString());
		}

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/actividades/actualizar")
	public ResponseEntity<String> actualizarActividad(@RequestBody FormRegistrarActividad formRegistrarActividad){

		Trabajo trabajo = trabajoRepository.findById(formRegistrarActividad.getId()).get();

		trabajo.setPagohora(formRegistrarActividad.getPagohora().floatValue());
		trabajo.setMinutos(formRegistrarActividad.getTiempo().floatValue());

		System.out.println(trabajo);
		trabajoRepository.save(trabajo);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/actividad/{id}/eliminar")
	public ResponseEntity<String> eliminarActividad(@PathVariable int id){

		Trabajo actividad = trabajoRepository.findById(id).get();
		plantacionTrabajoDao.eliminarTrabajoPlantacionByIdTrabajo(id);
		trabajoRepository.delete(actividad);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/actividad/{id}")
	public Trabajo buscarActividadById(@PathVariable int id){
		return trabajoRepository.findById(id).get();
	}

	@GetMapping("/actividades")
	public List<?> getActividades(@RequestParam int posicion, @RequestParam int maxresults){
		return trabajoDao.obetnerTrabajosByPag(maxresults, (posicion - 1) * maxresults);
	}

	@GetMapping("/actividades/datos/{año}")
	public List<Dato> getDatosEstadisticos(@PathVariable int año){
		return trabajoDao.getTiempoPorTrabajoByAño(año);
	}

	@GetMapping("/actividades/datos")
	public List<Dato> getDatosEstadisticos(@RequestParam int año, @RequestParam int mes){
		return trabajoDao.getTiempoPorTrabajoByMes(mes,año);
	}

	@GetMapping("/actividades/semana")
	public List<Dato> getDatosSemanas(@RequestParam int año){
		return trabajoDao.getTiempoPorSemana(año);
	}


}
