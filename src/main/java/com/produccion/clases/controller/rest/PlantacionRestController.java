package com.produccion.clases.controller.rest;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import com.produccion.clases.dao.*;
import com.produccion.clases.dao.Repository.PlantacionRepository;
import com.produccion.clases.entidades.Plantacion;
import com.produccion.clases.util.*;
import com.produccion.clases.util.formularios.FormActualizarPlantacion;
import com.produccion.clases.util.formularios.FormRegistrarPlantacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest")
public class PlantacionRestController {
    @Autowired
    private PlantacionConsultas plantacionDao;
    @Autowired
    private PlantacionRepository plantacionRepository;
    @Autowired
    private PlantacionInsumoConsultas plantacionInsumoConsultas;
    @Autowired
    private PlantacionTrabajoConsultas plantacionTrabajoConsultas;


    @PostMapping("/plantaciones/insertar")
    public ResponseEntity<String> agregarPlantacion(@RequestBody FormRegistrarPlantacion formulario) {
        Date fecha = formulario.getDatefecha();

        int canteros = formulario.getCanteros();
        int cuadro = formulario.getCuadro();

        Plantacion p = new Plantacion(formulario.getIdplanta(), canteros, cuadro, fecha);
        plantacionRepository.save(p);

        return new ResponseEntity<>(HttpStatus.OK);
    }


    @PutMapping("/plantaciones/actualizar")
    public ResponseEntity<String> actualizarPlantacion(@RequestBody FormActualizarPlantacion formulario) {
        Plantacion plantacion = plantacionRepository.findById(formulario.getId()).get();

        switch (formulario.getEstado()) {
            case 0:
                plantacion.iniciar();
                break;
            case 1:
                plantacion.producir();
                break;
            case 2:
                plantacion.finaLizarProduccion();
                break;
            default:
        }

        plantacion.setSurcos(formulario.getCanteros());
        plantacionRepository.save(plantacion);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/plantaciones/{id}/eliminar")
    public ResponseEntity<String> eliminarPlantacion(@PathVariable Integer id){
        if (id != null){
            plantacionTrabajoConsultas.elimininarTrabajoPlantacionByIdPlantacion(id);
            plantacionInsumoConsultas.deletePlantacionmInsumoByIdPlantacion(id);
            plantacionRepository.deleteById(id);
            System.out.println("Plantacion:" + id + " eliminado");
        }else {
            System.out.println("id no encontrado");
        }

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/plantaciones")
    public List<Plantacion> obtenerTodasLasPlantaciones() {

        return plantacionDao.obtenerTodasLasPlantaciones();
    }

    @GetMapping("/plantacioneshistoricas")
    public List<Plantacion> obtenerTodasLasPlantacionesHistoricas(@RequestParam int page,@RequestParam int maxResults) {
        return plantacionDao.obtenerPlantacionesRetiradas((page - 1) * maxResults, maxResults);
    }

    @GetMapping("/plantaciones/cultivo")
    public List<Plantacion> obtenerPlantacionesHistoricasByCultivo(@RequestParam int page, @RequestParam int idCultivo) {
        return plantacionDao.obtenerPlantacionesRetiradasByCultivo(page, idCultivo);
    }

    @GetMapping("/plantaciones/produciendo")
    public List<Plantacion> getAllPlantacionesEnProduccion() {
        return plantacionDao.getAllPlantacionesEnProduccion();
    }

    @GetMapping("/plantaciones/plantado")
    public List<Plantacion> getAllPlantacionesEnInicio() {
        return plantacionDao.getAllPlantacionesEnPlantacion();
    }

    //debo obtener plantaciones por tipo de producto
    public List<Plantacion> obtenerPlantacionesPorTipoDeCultivo(int idcultivo, List<Integer> estados) {
        return plantacionDao.obtenerPlantacionesPorTipoDeCultivo(idcultivo, estados);
    }

    @GetMapping("/plantaciones/producto/{idplanta}")
    public List<Plantacion> obtenerPlantacionesPorTipoDeCultivo(@PathVariable int idplanta) {

        return plantacionDao.obtenerPlantacionesPorTipoDeCultivo(idplanta, Arrays.asList(0, 1));
    }

    @GetMapping("plantaciones/estadisticas")
    public List<Dato> getDatosEstadisticos() {
        return plantacionDao.getCanterosPorPlantacionesActivas();
    }

}
