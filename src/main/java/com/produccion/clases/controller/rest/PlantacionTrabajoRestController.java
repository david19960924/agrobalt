package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.PlantacionTrabajoConsultas;
import com.produccion.clases.dao.Repository.PlantacionTrabajoRepository;
import com.produccion.clases.dao.Repository.TiposDeTrabajoRepository;
import com.produccion.clases.dao.Repository.TrabajoRepository;
import com.produccion.clases.dao.TrabajoConsultas;
import com.produccion.clases.entidades.PlantacionTrabajo;
import com.produccion.clases.entidades.Trabajo;
import com.produccion.clases.util.Dato;
import com.produccion.clases.util.formularios.FormRegistrarActividad;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest")
public class PlantacionTrabajoRestController {
    @Autowired
    private PlantacionTrabajoConsultas plantacionTrabajoDao;
    @Autowired
    private PlantacionTrabajoRepository plantacionTrabajoRepository;
    @Autowired
    private TrabajoRepository trabajoRepository;

    @GetMapping("/plantacionesgestion/{id}")
    public List<PlantacionTrabajo> getActividades(@PathVariable int id){
        return plantacionTrabajoDao.getTrabajosByPlantacion(id);
    }

    @PostMapping("/plantacion/{id}/actividad/registrar")
    public ResponseEntity<String> registrarActividad(@RequestBody FormRegistrarActividad form, @PathVariable int id){

        Trabajo trabajo = new Trabajo(id, (float)form.getTiempo(), form.getFechaDate());
        trabajoRepository.save(trabajo);

        PlantacionTrabajo plantacionTrabajo = new PlantacionTrabajo(id, trabajo);
        plantacionTrabajoRepository.save(plantacionTrabajo);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/plantacion/{id}/actividad/asociar/{idactividad}")
    public ResponseEntity<String> asociarActividad(@PathVariable int id, @PathVariable int idactividad){

        PlantacionTrabajo plantacionTrabajo = new PlantacionTrabajo(id, idactividad);
        plantacionTrabajoRepository.save(plantacionTrabajo);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/plantacion/{id}/actividad/grafico")
    public List<Dato> getDatosActividad(@PathVariable int id) {
        return plantacionTrabajoDao.getGraficoTrabajoByPlantacion(id);
    }
}
