package com.produccion.clases.controller.rest;


import java.util.List;

import com.produccion.clases.dao.*;
import com.produccion.clases.dao.Repository.PedidoRepository;
import com.produccion.clases.entidades.*;
import com.produccion.clases.util.*;
import com.produccion.clases.util.formularios.FormPedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/rest")
public class PedidoRestController {
	@Autowired
	private PedidosConsultas pedidosDao;
	@Autowired
	private PedidoRepository pedidoRepository;

	//crud
	@PostMapping("/pedido/nuevo")
	public ResponseEntity<String> registrarPedido(@RequestBody FormPedido formPedido){

		Pedido pedido = new Pedido(formPedido.getId_producto(), formPedido.getCantidad(), formPedido.getId_venta(), formPedido.getId_plantacion());

		pedidoRepository.save(pedido);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/pedido/{id}/actualizar")
	public ResponseEntity<String> actualizarPedido(@PathVariable int id, @RequestBody FormPedido formulario) {

	    if (pedidoRepository.existsById(id)) {

			Pedido pedido_actual = pedidoRepository.findById(id).get();
	    	pedido_actual.setCantidad(formulario.getCantidad());
	    	pedido_actual.setPrecio(formulario.getPrecio());
	    	pedidoRepository.save(pedido_actual);

			return new ResponseEntity<>(HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }
	}


	@DeleteMapping("/pedido/{id}/eliminar")
	public ResponseEntity<String> eliminarPedido(@PathVariable int id){

		if (pedidoRepository.existsById(id)) {

			pedidosDao.eliminarPedido(id);
			System.out.println("El pedido con ID " + id + " si existe");
		} else {
			System.out.println("El pedido con ID " + id + " no existe");
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(HttpStatus.OK);
	}

	/*ventas*/
	@GetMapping("/ventas/pedidos/{idventa}")
	public List<Pedido> obtenerPedidoPorVenta(@PathVariable int idventa){
		return pedidosDao.getPedidosByVenta(idventa);
	}

	@GetMapping("/ventas/ingresos/{año}")
	public List<Dato> getIngresosPorMesesDelAño(@PathVariable int año){
		return pedidosDao.obtenerIngresosMensualesByAño(año);
	}

	@GetMapping("/productos/pedidos")
	public List<Dato> getProductosPedidos() {
		return pedidosDao.getPedidosPorProductos();
	}
	@GetMapping("/pedidos/acumulados")
	public List<Object []> getPedidosAcumulados(@RequestParam int año, int mes){
		return pedidosDao.getPedidosPorProductoByMes(año, mes);
	}

	/*Productos*/

	@GetMapping(value = "/productos/ingresos")
	public List<Dato> obtenerIngresosPorProductos()
	{
		return pedidosDao.getIngresosPorProductos(16);
	}

	@GetMapping(value = "/plantacion/produccion")
	public List<Dato> produccionPorPlantacion(@RequestParam int id){
		return pedidosDao.getProduccionPorSemanasByPlantacion(id);
	}

	@GetMapping(value = "/plantacion/ingresos")
	public List<Dato> ingresosPorPlantacion(@RequestParam int id){
		return pedidosDao.getIngresosPorSemanaByPlantacion(id);
	}

	@GetMapping(value = "/plantacion/precios")
	public List<Dato> preciosPorPlantacion(@RequestParam int id){
		return pedidosDao.getPreciosPromedioPorSemanaByPlantacion(id);
	}

	/*consultas por plantaciones*/
	@GetMapping("/plantacion/{id}/pedidos")
	public List<Pedido> getPedidos(@PathVariable int id){
		return pedidosDao.getPedidosByPlantacion(id);
	}

	@GetMapping("/plantacion/{id}/productos")
	public List<Object []> getProductos(@PathVariable int id){
		return pedidosDao.getTotalProductosByPlantacion(id);
	}

	@GetMapping("/plantaciones/ingresos")
	public List<Dato> getIngresos(){
		return pedidosDao.getPedidosPorPlantaciones();
	}

	@GetMapping("/plantaciones/produccion")
	public List<Dato> getProduccion(){
		return pedidosDao.getProductosPorCanteroEstandarPorPlantaciones();
	}

	@GetMapping("/produccion/{año}")
	public List<Dato> getProduccionByAño(@PathVariable int año){
		return pedidosDao.getProductosPorMesesByAño(año);
	}
}
