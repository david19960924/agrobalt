package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.TipoDeTrabajo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TiposDeTrabajoRepository extends CrudRepository<TipoDeTrabajo, Integer> {
    List<TipoDeTrabajo> findAllByOrderByNombre();
}
