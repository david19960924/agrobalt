package com.produccion.clases.controller.web;


import com.produccion.clases.dao.PlantacionConsultas;
import com.produccion.clases.dao.Repository.PlantacionRepository;
import com.produccion.clases.dao.Repository.VentaRepository;
import com.produccion.clases.dao.VentasDao;
import com.produccion.clases.entidades.Plantacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.produccion.clases.entidades.Venta;


@Controller
@RequestMapping("/agrobalt")
public class WebController {

    @Autowired
    private PlantacionRepository plantacionRepository;
    @Autowired
    private VentaRepository ventaRepository;

    /*index*/
   @GetMapping("")
   public String getIndexPage(Model model) {
       return "index";
   }

   /*ventas*/
        //pedidos
   @GetMapping("/productos")
   public String getProductos(Model model) {
       return "productos";
   }
    @GetMapping("/clientes")
    public String getClientesPage(Model model) {
       return "clientes";
    }

    @GetMapping("/ventas")
    public String getVentasPage(Model model) {
    	return "ventas";
    }

    @GetMapping("/pedidos/{idventa}")
    public String getPedidos(Model model, @PathVariable int idventa) {
        Venta venta = ventaRepository.findById(idventa).get();
        //ventasDao.getVentaById(idventa);
        model.addAttribute("venta", venta);
        return "pedidos_edicion";
    }


    @GetMapping("/ventas/actividadsemanal")
    public String getActividadSemanal(Model model){
        return "actividadsemanal";
    }



    /*produccion*/
    @GetMapping("/plantaciones")
    public String getPlantaciones(Model model) {
    	return "plantaciones";
    }

    @GetMapping("/plantaciones/informe")
    public String getPlantacionesInforme(Model model){
        return "plantaciones_informe";
    }

    @GetMapping("/plantaciongestion/{id}")
    public String getPlantacionGestion(Model model, @PathVariable int id) {
        Plantacion p = plantacionRepository.findById(id).get();//plantacionDAO.obtenerPlantacionPorId(id);
        model.addAttribute("plantacion",p);
        return "plantaciongestionable";
    }

    /*insumos*/
    @GetMapping("/insumos")
    public String getInsumos(Model model) {
    	return "insumos";
    }

    @GetMapping("/tipoinsumos")
    public String getTipoInsumos(Model model){
        return "tipo_insumos";
    }

    /*trabajos*/
    @GetMapping("/actividades")
    public String getActividades(Model model) {
    	return "actividades";
    }

    /*empleados*/
    @GetMapping("/empleados")
    public String getEmpleados(Model model){
        return "empleados";
    }
}
