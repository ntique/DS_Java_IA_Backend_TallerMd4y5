package com.devsenior.sillon.compartido;

import java.time.LocalDateTime;

public class ErrorRespuesta {

    private int status;
    private String error;
    private String mensaje;
    private LocalDateTime timestamp;

    public ErrorRespuesta() {
    }

    public ErrorRespuesta(int status, String error, String mensaje, LocalDateTime timestamp) {
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}