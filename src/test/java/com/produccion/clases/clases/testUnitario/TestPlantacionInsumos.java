package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.PlantacionInsumoConsultas;
import com.produccion.clases.entidades.PlantacionInsumo;
import com.produccion.clases.util.Dato;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TestPlantacionInsumos {
    @Autowired
    private PlantacionInsumoConsultas plantacionInsumoDao;

    @Test
    void verInsumos(){
        List<PlantacionInsumo> plantacionInsumos = plantacionInsumoDao.getInsumosByPlantacion(77);

        System.out.println(plantacionInsumos.size());
        for (PlantacionInsumo plantacionInsumo : plantacionInsumos){
            System.out.println(plantacionInsumo.toString());
        }
    }

    @Test
    void verCostos(){
        List<Dato> costos = plantacionInsumoDao.getCostosEnInsumosByPlantacion(77);

        for (Dato dato: costos){
            System.out.println(dato.toString());
        }
    }
}
