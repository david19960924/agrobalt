package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.PlantacionInsumoConsultas;
import com.produccion.clases.dao.Repository.InsumoRepository;
import com.produccion.clases.dao.Repository.PlantacionInsumoRepository;
import com.produccion.clases.entidades.Insumo;
import com.produccion.clases.entidades.PlantacionInsumo;
import com.produccion.clases.util.Dato;
import com.produccion.clases.util.formularios.FormRegistrarInsumo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/plantacioninsumos")
public class PlantacionInsumoRestController {
    @Autowired
    private PlantacionInsumoConsultas plantacionInsumoDao;
    @Autowired
    private InsumoRepository insumoRepository;
    @Autowired
    private PlantacionInsumoRepository plantacionInsumoRepository;


    @PostMapping("/registrar")
    public ResponseEntity<String> agregarInsumo(@RequestBody FormRegistrarInsumo inventario) {

        Insumo insumonuevo = new Insumo(inventario.getId_insumo(), inventario.getCantidad(),
                inventario.getPrecio_unitario(), inventario.getDatefecha());

        insumonuevo = insumoRepository.save(insumonuevo);

        if (inventario.getIdplantacion() != 0){

            PlantacionInsumo plantacionInsumo = new PlantacionInsumo();
            plantacionInsumo.setIdplantacion(inventario.getIdplantacion());
            plantacionInsumo.setInsumo( insumonuevo);

            plantacionInsumoRepository.save(plantacionInsumo);
        }

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/plantacion/{id}/insumo/asociar/{idinsumo}")
    public ResponseEntity<String> asociarInsumo(@PathVariable int id, @PathVariable int idinsumo){
        PlantacionInsumo plantacionInsumo = new PlantacionInsumo();
        Insumo insumo = insumoRepository.findById(idinsumo).get();//insumodao.buscarInsumoById(idinsumo);

        plantacionInsumo.setInsumo(insumo);
        plantacionInsumo.setIdplantacion(id);

        //plantacionInsumoDao.addPlantacionInsumo(plantacionInsumo);
        plantacionInsumoRepository.save(plantacionInsumo);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/plantacion/{id}")
    public List<PlantacionInsumo> getInsumos(@PathVariable int id){
        return plantacionInsumoDao.getInsumosByPlantacion(id);
    }

    @GetMapping("/plantacion/{id}/datos")
    public List<Dato> getDatosInsumos(@PathVariable int id) {
        return plantacionInsumoDao.getCostosEnInsumosByPlantacion(id);
    }
}
