package com.prueba.job.spring_boot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.job.spring_boot.dto.InventarioDTO;
import com.prueba.job.spring_boot.entity.Producto;
import com.prueba.job.spring_boot.jsonapi.JsonApiResponseP;
import com.prueba.job.spring_boot.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/inventario")
public class InventarioController {
    private final ProductoService productoService;
    public InventarioController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @Operation(
        summary = "Consulta Inventario",
        description = "Consulta la cantidad disponible dle producto en el inventario mediante el id, retorna la estructura en Json:Api correspondiente"
    )
    @GetMapping("/{idProducto}")
    public JsonApiResponseP<InventarioDTO> consultarInventario(@PathVariable Integer idProducto) {
        Producto p = productoService.buscarPorId(idProducto);

        InventarioDTO dto = new InventarioDTO(p.getIdProducto(), p.getCantidad());

        return new JsonApiResponseP<>(
            new JsonApiResponseP.DataWrapper<>(
                "inventario",
                String.valueOf(idProducto),
                dto
            )
        );
    }
    @Operation(
        summary = "Actualizar la cantidad de un producto",
        description = "Actualiza la cantidad de un producto especifico, por id, retorna la estructura en Json:Api correspondiente"
    )
    @PutMapping("/actualizar")
    public JsonApiResponseP<InventarioDTO> actualizarInventario(@RequestBody InventarioDTO dto) {
        Producto p = productoService.buscarPorId(dto.getIdProducto());
        System.out.println("que se obtubo ?");
        System.out.println("pagina: "+ p.getIdProducto());
        p.setCantidad(dto.getCantidadDisponible());
        productoService.actualizar(p);
        System.out.println("Actualización inventario producto: " + p.getNombre());
        System.out.println("Id producto: "+ p.getIdProducto());
        System.out.println("Nueva cantidad: "+ dto.getCantidadDisponible());
        return new JsonApiResponseP<>(
            new JsonApiResponseP.DataWrapper<>(
                "inventario",
                String.valueOf(p.getIdProducto()),
                dto
            )
        );
    }
    
}
