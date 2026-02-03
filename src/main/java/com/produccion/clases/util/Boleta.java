package com.produccion.clases.util;

import com.produccion.clases.entidades.Cliente;
import com.produccion.clases.entidades.Pedido;
import com.produccion.clases.entidades.Venta;

import java.util.Date;
import java.util.List;

public class Boleta {

    private Date fechaInicial;
    private Date fechFinal;
    private List<Venta> ventas;
    private Cliente cliente;

    public Boleta(Date fechaInicial, Date fechFinal, List<Venta> ventas, Cliente cliente){
        this.ventas = ventas;
        this.fechaInicial = fechaInicial;
        this.fechFinal = fechFinal;
        this.cliente = cliente;
    }

    public void addVenta(Venta venta){
        ventas.add(venta);
    }

    public Date getFechaInicial() {
        return fechaInicial;
    }

    public Date getFechFinal() {
        return fechFinal;
    }

    public List<Venta> getVentas() {
        return ventas;
    }

    public float getPago(){
        float pago = 0;
        for (Venta venta: ventas){
            pago += venta.getMonto();
        }
        return pago;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
