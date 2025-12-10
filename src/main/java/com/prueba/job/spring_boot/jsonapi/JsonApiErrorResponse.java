package com.prueba.job.spring_boot.jsonapi;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JsonApiErrorResponse {

    private List<JsonApiError> errors;

    // Método de utilidad para crear un error simple
    public static JsonApiErrorResponse from(String status, String title, String detail) {
        return new JsonApiErrorResponse(
            List.of(new JsonApiError(status, title, detail))
        );
    }
}
