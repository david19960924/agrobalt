package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.Repository.EmpleadoRepository;
import com.produccion.clases.entidades.Empleado;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Iterator;
import java.util.List;

@SpringBootTest
public class TestEmpleado {
    @Autowired
    EmpleadoRepository empleadoRepository;

    @Test
    void verEmpleados(){
       Iterable<Empleado> iterable = empleadoRepository.findAll();

        for (Empleado empleado : iterable) {
            System.out.println(empleado.toString());
        }

        List<Empleado> empleados = empleadoRepository.findAllByOrderByNombre();

        for (Empleado empleado: empleados){
            System.out.println(empleado.toString());
        }
    }
}
