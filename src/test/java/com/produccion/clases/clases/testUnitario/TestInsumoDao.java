package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.InsumoConsultas;
import com.produccion.clases.entidades.Insumo;
import com.produccion.clases.util.Dato;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TestInsumoDao {
    @Autowired
    private InsumoConsultas insumoDAO;

    @Test
    void verInsumos(){
        List<Insumo> insumos = insumoDAO.obetenerInsumosPaginadosByFechaDesc(0, 20);

        Assertions.assertTrue(insumos.size() == 20);
        List<Dato> datos = insumoDAO.getCostosMensualesPorTodosLosInsumosByYear(2025);

        Assertions.assertEquals(datos.size(), 12);
        //Assertions.assertEquals(datos.get(0).getDatoY(), 0);


    }
}
