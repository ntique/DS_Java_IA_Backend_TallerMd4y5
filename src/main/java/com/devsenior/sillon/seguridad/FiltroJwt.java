package com.devsenior.sillon.seguridad;

import com.devsenior.sillon.usuario.Rol;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class FiltroJwt extends OncePerRequestFilter {

    private final JwtServicio jwt;

    public FiltroJwt(JwtServicio jwt) {
        this.jwt = jwt;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                Claims claims = jwt.leer(token);
                Long usuarioId = Long.valueOf(claims.getSubject());
                Object rawSalonId = claims.get("salonId");
                Long salonId = (rawSalonId instanceof Number n) ? n.longValue() : null;
                String email = claims.get("email", String.class);
                String rolTexto = claims.get("rol", String.class);
                Rol rol = rolTexto != null ? Rol.valueOf(rolTexto) : Rol.DUENO;

                UsuarioPrincipal principal = new UsuarioPrincipal(usuarioId, salonId, email, rol);
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                principal,
                                null,
                                List.of(new SimpleGrantedAuthority("ROLE_" + rol.name())));
                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (Exception ex) {
                System.err.println("Error JWT: " + ex.getClass().getName() + " - " + ex.getMessage());
                SecurityContextHolder.clearContext();
            }
        }
        filterChain.doFilter(request, response);
    }
}