package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.Producto;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductoRepository extends CrudRepository<Producto, Integer> {
    List<Producto> findAllByOrderByNombre();
}
