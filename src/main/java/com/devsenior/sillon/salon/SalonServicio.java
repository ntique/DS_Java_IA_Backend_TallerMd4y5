package com.devsenior.sillon.salon;

import com.devsenior.sillon.compartido.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalonServicio {

    private final SalonRepository repositorio;

    public SalonServicio(SalonRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional(readOnly = true)
    public SalonRespuesta obtener(Long salonId) {
        return SalonRespuesta.de(buscar(salonId));
    }

    @Transactional
    public SalonRespuesta actualizar(Long salonId, SalonActualizacion a) {
        if (!a.getHoraApertura().isBefore(a.getHoraCierre())) {
            throw ApiException.conflicto("La hora de apertura debe ser anterior a la de cierre");
        }
        Salon s = buscar(salonId);
        if (a.getNombre() != null && !a.getNombre().isBlank()) {
            s.setNombre(a.getNombre().trim());
        }
        if (a.getCiudad() != null) {
            s.setCiudad(a.getCiudad());
        }
        if (a.getDireccion() != null) {
            s.setDireccion(a.getDireccion());
        }
        if (a.getTelefono() != null) {
        s.setTelefono(a.getTelefono());
        }
        ConfiguracionSalon c = s.getConfiguracion();
        c.setHoraApertura(a.getHoraApertura());
        c.setHoraCierre(a.getHoraCierre());
        c.setAbreDomingos(a.isAbreDomingos());
        c.setIntervaloMinutos(a.getIntervaloMinutos());
        return SalonRespuesta.de(repositorio.save(s));
    }

    private Salon buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> ApiException.noEncontrado("Salón no encontrado"));
    }
}