package com.prueba.job.spring_boot.dto;

public class InventarioDTO {
    private Integer idProducto;
    private Integer cantidadDisponible;
    
    public InventarioDTO() {
    }

    public InventarioDTO(Integer idProducto, Integer cantidad){
        this.idProducto = idProducto;
        this.cantidadDisponible = cantidad;
    }

    public Integer getIdProducto() {
        return idProducto;
    }
    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }
    public Integer getCantidadDisponible() {
        return cantidadDisponible;
    }
    public void setCantidadDisponible(Integer cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }
}
