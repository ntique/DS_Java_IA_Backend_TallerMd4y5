package com.devsenior.sillon.auth;

public class AuthRespuesta {

    private final String token;
    private final Long usuarioId;
    private final String nombre;
    private final String email;
    private final String rol;
    private final Long salonId;
    private final String salonSlug;

    public AuthRespuesta(
            String token,
            Long usuarioId,
            String nombre,
            String email,
            String rol,
            Long salonId,
            String salonSlug) {
        this.token = token;
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.salonId = salonId;
        this.salonSlug = salonSlug;
    }

    public String getToken() {
        return token;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getRol() {
        return rol;
    }

    public Long getSalonId() {
        return salonId;
    }

    public String getSalonSlug() {
        return salonSlug;
    }
}