package com.prueba.job.spring_boot.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.job.spring_boot.entity.Producto;
import com.prueba.job.spring_boot.repository.ProductoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductoRepository repository;

    @Autowired
    private ObjectMapper mapper;

    private Integer idGuardado;

    @Value("${api.key}")
    private String API_KEY;

    @BeforeEach
    void setup() {

        Producto p = new Producto();
        p.setNombre("Test Producto");
        p.setValor(1000);
        p.setCantidad(10);
        p.setDescripcion("Producto de prueba");

        idGuardado = repository.save(p).getIdProducto();
    }

    @Test
    void obtenerProductoPorId_respuesta200() throws Exception {
        mockMvc.perform(get("/producto/" + idGuardado).header("x-api-key", API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.type").value("producto"))
                .andExpect(jsonPath("$.data.attributes.idProducto").value(idGuardado))
                .andExpect(jsonPath("$.data.attributes.nombre").value("Test Producto"));
    }

    @Test
    void obtenerProductoPorId_noExiste_respuesta404() throws Exception {
        mockMvc.perform(get("/producto/-1").header("x-api-key", API_KEY))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearProducto_respuesta200() throws Exception {
        Producto nuevo = new Producto();
        nuevo.setNombre("Nuevo");
        nuevo.setValor(500);
        nuevo.setCantidad(5);
        nuevo.setDescripcion("Nuevo producto");

        mockMvc.perform(post("/producto/crear").header("x-api-key", API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(nuevo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.attributes.nombre").value("Nuevo"));
    }

    @Test
    void actualizarProducto_respuesta200() throws Exception {

        Producto actualizado = repository.findById(idGuardado).get();
        actualizado.setNombre("Actualizado");
        actualizado.setCantidad(99);

        mockMvc.perform(put("/producto/actualizar").header("x-api-key", API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(actualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.attributes.nombre").value("Actualizado"))
                .andExpect(jsonPath("$.data.attributes.cantidad").value(99));

        Producto guardado = repository.findById(idGuardado).get();
        assertThat(guardado.getNombre()).isEqualTo("Actualizado");
    }

    @Test
    void actualizarProducto_noExiste_respuesta404() throws Exception {

        Producto p = new Producto();
        p.setIdProducto(-999);
        p.setNombre("X");
        p.setValor(10);
        p.setCantidad(1);
        p.setDescripcion("X");

        mockMvc.perform(put("/producto/actualizar").header("x-api-key", API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(p)))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminarProducto_respuesta200() throws Exception {
        mockMvc.perform(delete("/producto/eliminar/" + idGuardado).header("x-api-key", API_KEY))
                .andExpect(status().isNoContent());

        assertThat(repository.existsById(idGuardado)).isFalse();
    }

    @Test
    void eliminarProducto_noExiste_respuesta404() throws Exception {
        mockMvc.perform(delete("/producto/eliminar/999").header("x-api-key", API_KEY))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearProducto_jsonInvalido_respuesta400() throws Exception {
        String json = "{ \"nombre\": 123, \"valor\": \"xxx\",, }";

        mockMvc.perform(post("/producto/crear").header("x-api-key", API_KEY)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listarProductosPaginado_respuesta200() throws Exception {
        mockMvc.perform(get("/producto/listar?pagina=0&tamanio=10").header("x-api-key", API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").exists());
    }
}
