package com.produccion.clases.controller.rest;

import java.util.List;

import com.produccion.clases.dao.Repository.CultivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.produccion.clases.entidades.Cultivo;
import com.produccion.clases.util.formularios.FormRegistrarPlanta;


@RestController
@RequestMapping("/rest")
public class CultivoRestController {
	@Autowired
	private CultivoRepository cultivoRepository;
	
	@GetMapping("/plantas")
	public List<?> obtenerTodosLosTiposDeCultivos(){
		return cultivoRepository.findAllByOrderByNombre();
	}
	
	@PostMapping("/planta/registrar")
	public ResponseEntity<String> registrarPlanta(@RequestBody FormRegistrarPlanta formulario){

		Cultivo cultivo = new Cultivo();
		cultivo.setNombre(formulario.getNombre());

		cultivoRepository.save(cultivo);

		return new ResponseEntity<>(HttpStatus.OK);
	} 
}
