package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.Cliente;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ClienteRepository extends CrudRepository<Cliente, Integer> {
    List<Cliente> findAllByOrderByNombre();
}
