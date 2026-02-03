package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.VentasDao;
import com.produccion.clases.entidades.Pedido;
import com.produccion.clases.entidades.Venta;
import com.produccion.clases.util.Boleta;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TestVentaDao {
    @Autowired
    VentasDao ventaDao;

    @Test
    void verVentas(){
        List<Venta> ventas = ventaDao.obtenerVentas(20, 5);

        List<Pedido> pedidos;
        for (Venta venta: ventas){
            System.out.println(venta.toString());
        }

    }
}
