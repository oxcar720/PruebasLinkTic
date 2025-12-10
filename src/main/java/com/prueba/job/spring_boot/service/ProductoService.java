package com.prueba.job.spring_boot.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.prueba.job.spring_boot.entity.Producto;
import com.prueba.job.spring_boot.exceptions.RecursoNoEncontradoException;
import com.prueba.job.spring_boot.repository.ProductoRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public Producto crear(Producto p) {
        return repository.save(p);
    }

    public Producto actualizar(Producto p) {
        if (!repository.existsById(p.getIdProducto())) {
            throw new RecursoNoEncontradoException("El producto con ID " + p.getIdProducto() + " no existe.");
        }
        return repository.save(p);
    }

    public Page<Producto> listarPaginado(int pagina, int tamanio) {
        Pageable pageable = PageRequest.of(pagina, tamanio);
        return repository.findAll(pageable);
    }

    public Producto buscarPorId(int id) {
        return repository.findById(id)
                .orElseThrow(() -> 
                new RecursoNoEncontradoException("El producto con ID " + id + " no existe.")
            );
    }

    public void eliminar(int id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException("El producto con ID " + id + " no existe.");
        }
        repository.deleteById(id);
    }
    
}
