package com.devsenior.sillon.seguridad;

import com.devsenior.sillon.usuario.Rol;

public class UsuarioPrincipal {

    private final Long usuarioId;
    private final Long salonId;
    private final String email;
    private final Rol rol;

    public UsuarioPrincipal(Long usuarioId, Long salonId, String email, Rol rol) {
        this.usuarioId = usuarioId;
        this.salonId = salonId;
        this.email = email;
        this.rol = rol;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getSalonId() {
        return salonId;
    }

    public String getEmail() {
        return email;
    }

    public Rol getRol() {
        return rol;
    }
}