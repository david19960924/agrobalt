package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.Repository.TipoDeInsumoRepository;
import com.produccion.clases.entidades.TipoDeInsumo;
import com.produccion.clases.util.formularios.FormNuevoInsumo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/tipoinsumo")
public class TipoInsumoRestController {
    @Autowired
    private TipoDeInsumoRepository tipoInsumoRepository;

    /*CRUD tipo de Insumos*/
    @GetMapping("/todos")
    public List<?> obtenerTodosLosInsumos(){
        return tipoInsumoRepository.findAllByOrderByNombre();
    }

    @PostMapping("/nuevo")
    public ResponseEntity<String> nuevoInsumo(@RequestBody FormNuevoInsumo formulario){
        TipoDeInsumo insumo = new TipoDeInsumo(formulario.getNombre(), formulario.getUnidad(), formulario.getCategoria());

        //System.out.println(insumo.toString());
        tipoInsumoRepository.save(insumo);
        return new ResponseEntity<String>(HttpStatus.OK);
    }
}
