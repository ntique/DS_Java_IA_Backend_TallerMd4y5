package com.devsenior.sillon.auth;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthServicio servicio;

    public AuthController(AuthServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthRespuesta registro(@Valid @RequestBody RegistroSolicitud s) {
        return servicio.registrar(s);
    }

    @PostMapping("/login")
    public AuthRespuesta login(@Valid @RequestBody LoginSolicitud s) {
        return servicio.login(s);
    }
}