package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.Cultivo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CultivoRepository extends CrudRepository<Cultivo, Integer> {
    List<Cultivo> findAllByOrderByNombre();
}
