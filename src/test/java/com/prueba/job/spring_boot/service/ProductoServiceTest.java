package com.prueba.job.spring_boot.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.prueba.job.spring_boot.entity.Producto;
import com.prueba.job.spring_boot.exceptions.RecursoNoEncontradoException;
import com.prueba.job.spring_boot.repository.ProductoRepository;
import com.prueba.job.spring_boot.service.ProductoService;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        producto = new Producto();
        producto.setIdProducto(1);
        producto.setNombre("Producto Test");
        producto.setValor(1000);
        producto.setCantidad(10);
        producto.setDescripcion("Descripción Test");
    }

    @Test
    void crearProducto_deberiaGuardarProducto() {
        when(repository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.crear(producto);

        assertEquals(producto.getNombre(), resultado.getNombre());
        verify(repository, times(1)).save(producto); // Verifica que se llamó al método save
    }

    @Test
    void actualizarProducto_deberiaActualizarProducto() {
        when(repository.existsById(producto.getIdProducto())).thenReturn(true);
        when(repository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.actualizar(producto);

        assertEquals(producto.getIdProducto(), resultado.getIdProducto());
        verify(repository, times(1)).save(producto);
    }

    @Test
    void actualizarProducto_noExistente_deberiaLanzarExcepcion() {
        when(repository.existsById(producto.getIdProducto())).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class, () -> {
            productoService.actualizar(producto);
        });

        verify(repository, never()).save(producto); // Verifica que no se llame al save
    }

    @Test
    void buscarPorId_deberiaRetornarProducto() {
        when(repository.findById(producto.getIdProducto())).thenReturn(java.util.Optional.of(producto));

        Producto resultado = productoService.buscarPorId(producto.getIdProducto());

        assertEquals(producto.getIdProducto(), resultado.getIdProducto());
        verify(repository, times(1)).findById(producto.getIdProducto());
    }

    @Test
    void buscarPorId_noExistente_deberiaLanzarExcepcion() {
        when(repository.findById(producto.getIdProducto())).thenReturn(java.util.Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> {
            productoService.buscarPorId(producto.getIdProducto());
        });

        verify(repository, times(1)).findById(producto.getIdProducto());
    }

    @Test
    void eliminarProducto_deberiaEliminarProducto() {
        when(repository.existsById(producto.getIdProducto())).thenReturn(true);

        productoService.eliminar(producto.getIdProducto());

        verify(repository, times(1)).deleteById(producto.getIdProducto());
    }

    @Test
    void eliminarProducto_noExistente_deberiaLanzarExcepcion() {
        when(repository.existsById(producto.getIdProducto())).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class, () -> {
            productoService.eliminar(producto.getIdProducto());
        });

        verify(repository, never()).deleteById(producto.getIdProducto());
    }

    @Test
    void listarPaginado_deberiaRetornarPaginaDeProductos() {
        Page<Producto> page = mock(Page.class);
        when(repository.findAll(PageRequest.of(0, 10))).thenReturn(page);

        Page<Producto> resultado = productoService.listarPaginado(0, 10);

        assertEquals(page, resultado);
        verify(repository, times(1)).findAll(PageRequest.of(0, 10));
    }
}
