package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.BalancesAndConsultas;
import com.produccion.clases.dao.PedidosConsultas;
import com.produccion.clases.dao.Repository.ClienteRepository;
import com.produccion.clases.dao.VentasDao;
import com.produccion.clases.entidades.Cliente;
import com.produccion.clases.entidades.Venta;
import com.produccion.clases.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/rest")
public class BalabcesAndConsultasRestController {
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private BalancesAndConsultas consultas;
    @Autowired
    private VentasDao ventasDao;
    @Autowired
    private PedidosConsultas pedidosDao;


    @GetMapping("/balances/{año}")
    public List<BalanceMensual> getBalances(@PathVariable int año){
        return consultas.getBalancesByAño(año);
    }

    @GetMapping("/balances")
    public List<BalanceAnual> getBalances(){
        return consultas.getBalances();
    }


    @GetMapping("/cuentas/fecha")
    public List<Boleta> getBoletasByFecha(@RequestParam int año, @RequestParam int mes, @RequestParam int dia){
        System.out.println(año + " " + mes + " " + dia);

        List<Boleta> boletas = new ArrayList<>();


        // Crear la fecha base usando los parámetros
        LocalDate currentDate = LocalDate.of(año, mes, dia);

        // Calcular el domingo (inicio de la semana) más cercano
        LocalDate inicioDeLaSemana = currentDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));

        // Calcular el viernes (6 días después del domingo)
        LocalDate finalDeLaSemana = inicioDeLaSemana.plusDays(5);

        // Convertir LocalDate a Date si es necesario
        Date startDate = localDateToDate(inicioDeLaSemana);
        Date endDate = localDateToDate(finalDeLaSemana);

        // Mostrar las fechas calculadas
        //System.out.println("Inicio de la semana (domingo): " + inicioDeLaSemana);
        //System.out.println("Fin de la semana (viernes): " + finalDeLaSemana);


        List<Cliente> clientes = clienteRepository.findAllByOrderByNombre();

        for (Cliente cliente: clientes){
            List<Venta> ventas = ventasDao.getVentasByCliente(cliente.getId(), startDate, endDate);

            if ( !ventas.isEmpty()){
                for (Venta venta: ventas){
                    venta.setPedidos( pedidosDao.getPedidosGroupNobreProductoByVenta(venta.getId()));
                }

                boletas.add( new Boleta( startDate, endDate, ventas,cliente));
            }
        }
        return boletas;
    }


    private Date localDateToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

}
