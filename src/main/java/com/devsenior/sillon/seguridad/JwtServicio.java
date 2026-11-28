package com.devsenior.sillon.seguridad;

import com.devsenior.sillon.usuario.Rol;
import com.devsenior.sillon.usuario.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtServicio {

    private final SecretKey llave;
    private final long expiracionMs;

    public JwtServicio(
            @Value("${jwt.secreto:clave-secreta-local-muy-larga-para-desarrollo-sillon-2026}") String secreto,
            @Value("${jwt.expiracion-ms:86400000}") long expiracionMs) {
        this.llave = Keys.hmacShaKeyFor(secreto.getBytes(StandardCharsets.UTF_8));
        this.expiracionMs = expiracionMs;
    }

    public String generarToken(Long usuarioId, Long salonId, String email, Rol rol) {
        Date ahora = new Date();
        Date expiracion = new Date(ahora.getTime() + expiracionMs);
        return Jwts.builder()
                .subject(String.valueOf(usuarioId))
                .claim("salonId", salonId)
                .claim("email", email)
                .claim("rol", rol.name())
                .issuedAt(ahora)
                .expiration(expiracion)
                .signWith(llave)
                .compact();
    }

    public String generar(Usuario usuario) {
        Long salonId = usuario.getSalon() != null ? usuario.getSalon().getId() : null;
        return generarToken(usuario.getId(), salonId, usuario.getEmail(), usuario.getRol());
    }

    public Claims parsearToken(String token) {
        return Jwts.parser()
                .verifyWith(llave)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Claims leer(String token) {
        return parsearToken(token);
    }
}