package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.TipoDeInsumo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TipoDeInsumoRepository extends CrudRepository<TipoDeInsumo, Integer> {
    List<TipoDeInsumo> findAllByOrderByNombre();
}
