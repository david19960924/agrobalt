package com.produccion.clases.dao.Repository;

import com.produccion.clases.entidades.Pedido;
import org.springframework.data.repository.CrudRepository;

public interface PedidoRepository extends CrudRepository<Pedido, Integer> {
}
