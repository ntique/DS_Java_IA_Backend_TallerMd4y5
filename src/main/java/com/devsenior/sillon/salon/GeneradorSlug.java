package com.devsenior.sillon.salon;

import java.text.Normalizer;
import org.springframework.stereotype.Component;

@Component
public class GeneradorSlug {

    private final SalonRepository repositorio;

    public GeneradorSlug(SalonRepository repositorio) {
        this.repositorio = repositorio;
    }

    public String generar(String nombre) {
        String base = Normalizer.normalize(nombre == null ? "" : nombre, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        if (base.isEmpty()) {
            base = "salon";
        }
        String slug = base;
        int n = 2;
        while (repositorio.existsBySlug(slug)) {
            slug = base + "-" + n++;
        }
        return slug;
    }
}