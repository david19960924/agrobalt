package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.PlantacionTrabajoConsultas;
import com.produccion.clases.entidades.PlantacionTrabajo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TestPlantacionTrabajo {
    @Autowired
    private PlantacionTrabajoConsultas plantacionTrabajoDao;

    @Test
    void verPlantacionTrabajos(){
        List<PlantacionTrabajo> plantacionTrabajos = plantacionTrabajoDao.getTrabajosByPlantacion(77);

        for (PlantacionTrabajo plantacionTrabajo : plantacionTrabajos){
            System.out.println(plantacionTrabajo.toString());
        }
    }
}
