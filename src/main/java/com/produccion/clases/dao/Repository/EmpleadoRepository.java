package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.Cultivo;
import com.produccion.clases.entidades.Empleado;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface EmpleadoRepository extends CrudRepository<Empleado, Integer> {
    List<Empleado> findAllByOrderByNombre();
    List<Empleado> findAllByOrderById();
}
