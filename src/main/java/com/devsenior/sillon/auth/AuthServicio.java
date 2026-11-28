package com.devsenior.sillon.auth;

import com.devsenior.sillon.compartido.ApiException;
import com.devsenior.sillon.salon.GeneradorSlug;
import com.devsenior.sillon.salon.Salon;
import com.devsenior.sillon.salon.SalonRepository;
import com.devsenior.sillon.seguridad.JwtServicio;
import com.devsenior.sillon.usuario.Rol;
import com.devsenior.sillon.usuario.Usuario;
import com.devsenior.sillon.usuario.UsuarioRepository;
import java.time.Clock;
import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServicio {

    private final UsuarioRepository usuarios;
    private final SalonRepository salones;
    private final GeneradorSlug slugs;
    private final PasswordEncoder encoder;
    private final JwtServicio jwt;
    private final Clock reloj;

    public AuthServicio(UsuarioRepository usuarios, SalonRepository salones, GeneradorSlug slugs,
                        PasswordEncoder encoder, JwtServicio jwt, Clock reloj) {
        this.usuarios = usuarios;
        this.salones = salones;
        this.slugs = slugs;
        this.encoder = encoder;
        this.jwt = jwt;
        this.reloj = reloj;
    }

    @Transactional
    public AuthRespuesta registrar(RegistroSolicitud s) {
        String email = s.getEmail() == null ? "" : s.getEmail().trim().toLowerCase();
        if (usuarios.existsByEmail(email)) {
            throw ApiException.conflicto("Ya existe un usuario con ese correo");
        }
        Salon salon = new Salon();
        salon.setNombre(s.getNombreSalon().trim());
        salon.setSlug(slugs.generar(s.getNombreSalon()));
        salon.setCiudad(s.getCiudad());
        salon.setDireccion(s.getDireccion());
        salon.setTelefono(s.getTelefono());
        salon.setFechaCreacion(LocalDateTime.now(reloj));
        salon = salones.save(salon);

        Usuario u = new Usuario();
        u.setNombre(s.getNombreDueno().trim());
        u.setEmail(email);
        u.setPassword(encoder.encode(s.getPassword()));
        u.setRol(Rol.DUENO);
        u.setSalon(salon);
        u = usuarios.save(u);

        return respuesta(u);
    }

    @Transactional(readOnly = true)
    public AuthRespuesta login(LoginSolicitud s) {
        String email = s.getEmail() == null ? "" : s.getEmail().trim().toLowerCase();
        Usuario u = usuarios.findByEmail(email)
                .filter(Usuario::isActivo)
                .filter(x -> encoder.matches(s.getPassword(), x.getPassword()))
                .orElseThrow(() -> ApiException.noAutenticado("Credenciales inválidas"));
        return respuesta(u);
    }

    private AuthRespuesta respuesta(Usuario u) {
        Salon s = u.getSalon();
        return new AuthRespuesta(
                jwt.generar(u),
                u.getId(),
                u.getNombre(),
                u.getEmail(),
                u.getRol().name(),
                s == null ? null : s.getId(),
                s == null ? null : s.getSlug()
        );
    }
}