package com.eurekabank.security;

import com.eurekabank.model.Usuario;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public final class SesionUsuario {
    private SesionUsuario() {}

    public static HttpSession iniciar(HttpServletRequest request, Usuario usuario) {
        HttpSession anterior = request.getSession(false);
        if (anterior != null) {
            anterior.invalidate();
        }
        HttpSession sesion = request.getSession(true);
        sesion.setMaxInactiveInterval(30 * 60);
        sesion.setAttribute("usuarioId", usuario.getIdUsuario());
        sesion.setAttribute("clienteId", usuario.getCliente().getIdCliente());
        sesion.setAttribute("clienteNombre", usuario.getCliente().getNombreCompleto());
        sesion.setAttribute("username", usuario.getUsername());
        sesion.setAttribute("rol", usuario.getRol());
        CsrfUtil.obtenerOGenerarToken(sesion);
        return sesion;
    }
}
