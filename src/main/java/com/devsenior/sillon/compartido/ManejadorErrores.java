package com.devsenior.sillon.compartido;

import java.time.Clock;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorErrores {

    private final Clock reloj;

    public ManejadorErrores(Clock reloj) {
        this.reloj = reloj;
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorRespuesta> manejarApiException(ApiException ex) {
        HttpStatus status = ex.getEstado() != null ? ex.getEstado() : HttpStatus.BAD_REQUEST;
        ErrorRespuesta respuesta = new ErrorRespuesta(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                LocalDateTime.now(reloj)
        );
        return ResponseEntity.status(status).body(respuesta);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorRespuesta> manejarErrorGeneral(Exception ex) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorRespuesta respuesta = new ErrorRespuesta(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage(),
                LocalDateTime.now(reloj)
        );
        return ResponseEntity.status(status).body(respuesta);
    }
}