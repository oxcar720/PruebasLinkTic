package com.prueba.job.spring_boot.jsonapi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.prueba.job.spring_boot.exceptions.BadRequestException;
import com.prueba.job.spring_boot.exceptions.RecursoNoEncontradoException;

@RestControllerAdvice
public class GlobalExceptionHandlerJsonApi {
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<JsonApiErrorResponse> handleRecursoNoEncontrado(RecursoNoEncontradoException ex) {
        JsonApiErrorResponse errorResponseApiJson = JsonApiErrorResponse.from(
            String.valueOf(HttpStatus.NOT_FOUND.value()),
            "Recurso no encontrado",
            ex.getMessage()
        );
        return new ResponseEntity<>(errorResponseApiJson, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<JsonApiErrorResponse> handleBadRequest(BadRequestException ex) {
        JsonApiErrorResponse errorResponseApiJson = JsonApiErrorResponse.from(
                String.valueOf(HttpStatus.BAD_REQUEST.value()),
                "Solicitud incorrecta",
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponseApiJson, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<JsonApiErrorResponse> handleGeneral(Exception ex) {
        JsonApiErrorResponse errorResponseApiJson = JsonApiErrorResponse.from(
                String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()),
                "Error interno",
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponseApiJson, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<JsonApiErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String detail = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse(ex.getMessage());
        JsonApiErrorResponse errorResponseApiJson = JsonApiErrorResponse.from(
                String.valueOf(HttpStatus.BAD_REQUEST.value()),
                "Error de validación",
                detail
        );
        return new ResponseEntity<>(errorResponseApiJson, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<JsonApiErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String detail = "El parámetro '" + ex.getName() + "' debe ser del tipo " + ex.getRequiredType().getSimpleName();
        JsonApiErrorResponse errorResponseApiJson = JsonApiErrorResponse.from(
                String.valueOf(HttpStatus.BAD_REQUEST.value()),
                "Tipo de dato incorrecto",
                detail
        );
        return new ResponseEntity<>(errorResponseApiJson, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<JsonApiErrorResponse> handleJsonMalformed(HttpMessageNotReadableException ex) {
        JsonApiErrorResponse errorResponse = JsonApiErrorResponse.from(
                String.valueOf(HttpStatus.BAD_REQUEST.value()),
                "Formato JSON incorrecto",
                "El cuerpo de la solicitud contiene JSON inválido o no se pudo interpretar."
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }



}
