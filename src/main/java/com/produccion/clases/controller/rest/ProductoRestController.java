package com.produccion.clases.controller.rest;

import com.produccion.clases.dao.Repository.ProductoRepository;
import com.produccion.clases.entidades.Producto;
import com.produccion.clases.util.formularios.FormProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Console;
import java.util.List;

@RestController
public class ProductoRestController {
    @Autowired
    private ProductoRepository productoRepository;


    @GetMapping("/rest/productos")
    public List<Producto> getProducts() {
        return productoRepository.findAllByOrderByNombre();
    }

    @PostMapping("/rest/productos/registrar")
    public ResponseEntity<String> addProducto(@RequestBody FormProducto formProducto){
        Producto producto = new Producto(formProducto.getId(), formProducto.getNombre(), formProducto.getTipo_cultivo(),
                formProducto.getNombre_gondola());

        productoRepository.save(producto);
        System.out.println(producto.toString());
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
