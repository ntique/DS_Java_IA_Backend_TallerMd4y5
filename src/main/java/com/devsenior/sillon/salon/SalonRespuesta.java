package com.devsenior.sillon.salon;

import java.time.LocalTime;

public class SalonRespuesta {

    private final Long id;
    private final String nombre;
    private final String slug;
    private final Plan plan;
    private final String telefono;
    private final LocalTime horaApertura;
    private final LocalTime horaCierre;
    private final boolean abreDomingos;

    public SalonRespuesta(
            Long id,
            String nombre,
            String slug,
            Plan plan,
            String telefono,
            LocalTime horaApertura,
            LocalTime horaCierre,
            boolean abreDomingos) {
        this.id = id;
        this.nombre = nombre;
        this.slug = slug;
        this.plan = plan;
        this.telefono = telefono;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
        this.abreDomingos = abreDomingos;
    }

    public static SalonRespuesta de(Salon salon) {
        ConfiguracionSalon config = salon.getConfiguracion();
        return new SalonRespuesta(
                salon.getId(),
                salon.getNombre(),
                salon.getSlug(),
                salon.getPlan(),
                salon.getTelefono(),
                config != null ? config.getHoraApertura() : null,
                config != null ? config.getHoraCierre() : null,
                config != null && config.isAbreDomingos()
        );
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSlug() {
        return slug;
    }

    public Plan getPlan() {
        return plan;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalTime getHoraApertura() {
        return horaApertura;
    }

    public LocalTime getHoraCierre() {
        return horaCierre;
    }

    public boolean isAbreDomingos() {
        return abreDomingos;
    }
}