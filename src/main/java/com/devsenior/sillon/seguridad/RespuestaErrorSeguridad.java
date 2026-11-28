package com.devsenior.sillon.seguridad;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class RespuestaErrorSeguridad {

    private final Clock reloj;

    public RespuestaErrorSeguridad(Clock reloj) {
        this.reloj = reloj;
    }

    public void escribir(HttpServletResponse res, HttpStatus estado, String mensaje) throws IOException {
        String json = "{\"codigo\":" + estado.value()
                + ",\"error\":\"" + estado.getReasonPhrase() + "\""
                + ",\"mensaje\":\"" + mensaje + "\""
                + ",\"fecha\":\"" + LocalDateTime.now(reloj).withNano(0) + "\"}";
        res.setStatus(estado.value());
        res.setContentType("application/json;charset=UTF-8");
        res.getOutputStream().write(json.getBytes(StandardCharsets.UTF_8));
    }
}