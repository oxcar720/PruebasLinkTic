package com.prueba.job.spring_boot.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.job.spring_boot.dto.InventarioDTO;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class InventarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductoRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Integer idGuardado;

    @Value("${api.key}")
    private String API_KEY;

    @BeforeEach
    void setup() {

        Producto p = new Producto();
        p.setNombre("Laptop Test Inventario");
        p.setValor(1200);
        p.setCantidad(15);
        p.setDescripcion("Producto de prueba");

        idGuardado = repository.save(p).getIdProducto();
    }

    @Test
    void consultarInventario_deberiaRetornarCantidad() throws Exception {
        Producto p = repository.findById(idGuardado).get();
        mockMvc.perform(get("/inventario/" + idGuardado).header("x-api-key", API_KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.type").value("inventario"))
                .andExpect(jsonPath("$.data.attributes.idProducto").value(p.getIdProducto()))
                .andExpect(jsonPath("$.data.attributes.cantidadDisponible").value(p.getCantidad()));
    }

    @Test
    void consultarInventario_productoNoExiste_deberiaRetornar404() throws Exception {
        mockMvc.perform(get("/inventario/-999").header("x-api-key", API_KEY))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarInventario_deberiaActualizarCantidad() throws Exception {
        
        int nuevaCantidad=400;
        InventarioDTO dto = new InventarioDTO();
        dto.setIdProducto(idGuardado);
        dto.setCantidadDisponible(nuevaCantidad);
        

        mockMvc.perform(put("/inventario/actualizar").header("x-api-key", API_KEY)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.attributes.cantidadDisponible").value(nuevaCantidad));

        Producto actualizado = repository.findById(idGuardado).get();

        assert actualizado.getCantidad() == nuevaCantidad;
    }

    @Test
    void actualizarInventario_productoNoExiste_deberiaRetornar404() throws Exception {

        InventarioDTO dto = new InventarioDTO(
                -999,
                40
        );

        mockMvc.perform(put("/inventario/actualizar").header("x-api-key", API_KEY)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarInventario_jsonInvalido_deberiaRetornar400() throws Exception {

        String jsonInvalido = "{ \"idProducto\": \"abc\", \"cantidadDisponible\": 10 }";

        mockMvc.perform(put("/inventario/actualizar").header("x-api-key", API_KEY)
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonInvalido))
                .andExpect(status().isBadRequest());
    }
}
