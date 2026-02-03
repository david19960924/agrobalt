package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.PlantacionConsultas;
import com.produccion.clases.entidades.Plantacion;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TestPlantaciones {
    @Autowired
    PlantacionConsultas plantacionDAO;
    @Test
    void verPlantaciones(){

        List<Plantacion> plantaciones = plantacionDAO.obtenerTodasLasPlantaciones();
        assertThat(plantaciones).isNotNull();

        System.out.println("Todas las plantaciones");
        for (Plantacion p :
                plantaciones) {
            System.out.println(p.toString());
        }

        System.out.println("Plantaciones retiras por tipo de cultivo");

        plantaciones = plantacionDAO.obtenerPlantacionesRetiradasByCultivo(0, 14);
        assertThat(plantaciones).isNotNull();
        for (Plantacion p :
                plantaciones) {
            System.out.println(p.toString());
        }

    }


}
