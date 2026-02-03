package com.produccion.clases.controller.rest;


import java.util.List;

import com.produccion.clases.dao.PedidosConsultas;
import com.produccion.clases.dao.Repository.ClienteRepository;
import com.produccion.clases.dao.Repository.VentaRepository;
import com.produccion.clases.dao.VentasDao;
import com.produccion.clases.entidades.*;
import com.produccion.clases.util.formularios.FormRegistrarVenta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
/*
* PathVariable para objetos unicos
* RequestParam para busquedas
* RequestBody para crear o actualizar
* */

@RestController
@RequestMapping("/rest")
public class VentaRestController {
	@Autowired
	private VentasDao ventadao;
	@Autowired
	private VentaRepository ventaRepository;
	@Autowired
	private PedidosConsultas pedidosConsultas;

	@GetMapping("/ventas/pagina")
	public List<Venta> obtenerVentas(@RequestParam int maxresults, @RequestParam int posicion){

		return ventadao.obtenerVentas(maxresults, (posicion-1)*maxresults);
	}

	@PostMapping("/ventas/registrar")
	public ResponseEntity<String> getVentaEdicion(@RequestBody FormRegistrarVenta formRegVenta){

		Venta nueva_venta = new Venta(formRegVenta.getId_cliente(), formRegVenta.getFechaDate());
		ventaRepository.save(nueva_venta);

		String url = "/agrobalt/pedidos/" + nueva_venta.getId();
		return new ResponseEntity<>(url,HttpStatus.OK);
	}

	@GetMapping("/ventas/{idcliente}")
	public List<Venta> obtenerVentasPorCliente(@PathVariable int idcliente, @RequestParam int maxresults, @RequestParam int posicion){
		return ventadao.getVentasByCliente(idcliente, maxresults, posicion);
	}

    @PutMapping("/venta/{id}")
    public ResponseEntity<String> cambiarEstado(@PathVariable int id, @RequestParam int estado){
        Venta venta = ventaRepository.findById(id).get();//ventadao.getVentaById(id);
        venta.setCobrado(estado);
        ventaRepository.save(venta);
        return new ResponseEntity<>(HttpStatus.OK);
    }

	@PutMapping("/venta/{id}/actualizar")
	public ResponseEntity<String> cambiarEstado(@PathVariable int id, @RequestBody FormRegistrarVenta formRegistrarVenta){
		Venta venta = ventaRepository.findById(id).get();

		Cliente cliente = new Cliente();
		cliente.setId(formRegistrarVenta.getId_cliente());

		venta.setCliente(cliente);
		venta.setFecha(formRegistrarVenta.getFechaDate());

		ventaRepository.save(venta);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/venta/{id}/eliminar")
	public ResponseEntity<String> eliminarVenta(@PathVariable int id){
		int pedidoEliminados = pedidosConsultas.deletePedidosByVenta(id);
		System.out.println("Pedidos eliminados:" + pedidoEliminados);
		ventaRepository.deleteById(id);

		return new ResponseEntity<>(HttpStatus.OK);
	}


}
