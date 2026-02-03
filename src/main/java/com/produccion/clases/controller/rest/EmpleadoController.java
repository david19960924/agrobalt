package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.Repository.EmpleadoRepository;
import com.produccion.clases.entidades.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/empleados")
public class EmpleadoController {
    @Autowired
    private EmpleadoRepository empleadoRepository;
    @PostMapping("/registrar")
    public void agregarEmpleado(Empleado empleado){
        empleadoRepository.save(empleado);
    }

    @GetMapping("/todos")
    public List<Empleado> verEmpleados(){
        return empleadoRepository.findAllByOrderById();
    }


}
