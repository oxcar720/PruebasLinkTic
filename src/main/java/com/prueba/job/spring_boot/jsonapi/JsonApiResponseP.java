package com.prueba.job.spring_boot.jsonapi;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JsonApiResponseP<T> {
    private Object data;
    private Meta meta;
    public JsonApiResponseP(Object data) {
        this.data = data;
        this.meta = null;
    }

    @Data
    @AllArgsConstructor
    public static class DataWrapper<T> {
        private String type; 
        private String id;
        private T attributes;
    }

    @Data
    @AllArgsConstructor
    public static class Meta {
        private int pagina;
        private int tamanio;
        private int totalPaginas;
        private long totalElementos;
    }
}
