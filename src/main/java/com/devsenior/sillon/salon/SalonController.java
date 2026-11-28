package com.devsenior.sillon.salon;

import com.devsenior.sillon.seguridad.UsuarioPrincipal;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/salon")
public class SalonController {

    private final SalonServicio servicio;

    public SalonController(SalonServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public SalonRespuesta obtener(@AuthenticationPrincipal UsuarioPrincipal p) {
        return servicio.obtener(p.getSalonId());
    }

    @PutMapping
    public SalonRespuesta actualizar(@AuthenticationPrincipal UsuarioPrincipal p,
                                     @Valid @RequestBody SalonActualizacion a) {
        return servicio.actualizar(p.getSalonId(), a);
    }
}