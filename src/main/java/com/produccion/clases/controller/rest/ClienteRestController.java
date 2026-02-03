package com.produccion.clases.controller.rest;

import java.util.List;

import com.produccion.clases.dao.Repository.ClienteRepository;
import com.produccion.clases.dao.PedidosConsultas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.produccion.clases.entidades.Cliente;
import com.produccion.clases.util.Dato;
import com.produccion.clases.util.formularios.FormRegistrarCliente;

@RestController
@RequestMapping("/rest")
public class ClienteRestController {

	@Autowired
	private PedidosConsultas pedidosDao;
	@Autowired
	private ClienteRepository clienteRepository;
	

	/*crud*/
	@PostMapping("/cliente/registrar")
    public ResponseEntity<String> agregarCliente(@RequestBody FormRegistrarCliente formulario) {
        Cliente nuevo_cliente = new Cliente(null, formulario.getNombre());
		clienteRepository.save(nuevo_cliente);
        return ResponseEntity.ok("Datos guardados correctamente");
    }
	
	/*listable*/
	@GetMapping("/clientes")
	public Iterable<Cliente> obtenerTodosLosClientes(){
		return clienteRepository.findAllByOrderByNombre();
	}

	@GetMapping("/clientes/ingreso")
	public List<Dato> getIngresoClienteByMes(@RequestParam int año, @RequestParam int mes){
		return  pedidosDao.obetenerIngresosPorClienteSByMes(mes, año);
	}
}
