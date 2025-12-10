package com.prueba.job.spring_boot.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.prueba.job.spring_boot.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}
