package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.PedidosConsultas;
import com.produccion.clases.dao.Repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;

@SpringBootTest
public class TesPedido {
    @Autowired
    PedidoRepository pedidoRepository;
    @Autowired
    PedidosConsultas pedidosDao;

    @Test

    void insertarPedido(){
        //Integer idProducto = 1, idVenta = 931, idPlantacion = 83, cantidad = 50;
        //pedidoRepository.save( new Pedido(idProducto, cantidad, idVenta, idPlantacion));
        //Pedido pedido = pedidosDao.getPedidoById(1894);
        //System.out.println(pedido.toString());

    }
}
