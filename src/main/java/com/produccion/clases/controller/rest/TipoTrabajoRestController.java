package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.Repository.TiposDeTrabajoRepository;
import com.produccion.clases.entidades.TipoDeTrabajo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest")
public class TipoTrabajoRestController {
    @Autowired
    private TiposDeTrabajoRepository tiposDeTrabajoRepository;

    @PostMapping("/actividades/crear")
    public void registrarTrabajo(@RequestBody TipoDeTrabajo actividades){
        tiposDeTrabajoRepository.save(actividades);
    }

    @GetMapping("/tipodeactividades")
    public List<?> obtenerTodasLosTiposDeTrabajo(){
        return tiposDeTrabajoRepository.findAllByOrderByNombre();
    }
}
