package com.prueba.job.spring_boot.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.prueba.job.spring_boot.entity.Producto;
import com.prueba.job.spring_boot.jsonapi.JsonApiResponseP;
import com.prueba.job.spring_boot.service.ProductoService;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/producto")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @PostMapping("/crear")
    public JsonApiResponseP<Producto> crearProducto(@Valid @RequestBody Producto p) {
        Producto creado = service.crear(p);
        return new JsonApiResponseP<>(
            new JsonApiResponseP.DataWrapper<>(
                "producto",
                String.valueOf(creado.getIdProducto()), 
                creado
            ));
    }

    @PutMapping("/actualizar")
    public JsonApiResponseP<Producto> actualizarProducto(@Valid @RequestBody Producto p) {
        Producto actualizado = service.actualizar(p);
        return new JsonApiResponseP<>(
            new JsonApiResponseP.DataWrapper<>(
                "producto",
                String.valueOf(actualizado.getIdProducto()),
                actualizado
            )
        );
    }

    @GetMapping("/listar")
    public JsonApiResponseP<Producto> listarProductosPaginado(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int tamanio) {

        Page<Producto> page = service.listarPaginado(pagina, tamanio);

        List<JsonApiResponseP.DataWrapper<Producto>> data =
                page.getContent().stream()
                    .map(p -> new JsonApiResponseP.DataWrapper<>(
                            "producto",
                            String.valueOf(p.getIdProducto()),
                            p))
                    .toList();

        JsonApiResponseP.Meta meta = new JsonApiResponseP.Meta(
                pagina,
                tamanio,
                page.getTotalPages(),
                page.getTotalElements()
        );

        return new JsonApiResponseP<>(data, meta);
    }

    @GetMapping("/{id}")
    public JsonApiResponseP<Producto> obtenerPorId(@PathVariable Integer id) {
        Producto p = service.buscarPorId(id);
        return new JsonApiResponseP<>(
            new JsonApiResponseP.DataWrapper<>(
                "producto",
                String.valueOf(p.getIdProducto()),
                p
            )
        );
    }

    @DeleteMapping("/eliminar/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarProducto(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
