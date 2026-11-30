package com.eurekabank.controller;

import com.eurekabank.model.Usuario;
import com.eurekabank.security.CsrfUtil;
import com.eurekabank.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

/**
 * Controlador de autenticacion (RF01) con proteccion de sesion y hash BCrypt.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        if (ServletHelper.getClienteId(request) != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        ServletHelper.forward(request, response, "login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Optional<Usuario> autenticado = authService.autenticar(username, password);
        if (autenticado.isEmpty()) {
            request.setAttribute("error", "Usuario o contraseña incorrectos");
            ServletHelper.forward(request, response, "login.jsp");
            return;
        }

        HttpSession sesionPrevia = request.getSession(false);
        if (sesionPrevia != null) {
            sesionPrevia.invalidate();
        }

        Usuario usuario = autenticado.get();
        HttpSession nuevaSesion = request.getSession(true);
        nuevaSesion.setMaxInactiveInterval(30 * 60);
        nuevaSesion.setAttribute("usuarioId", usuario.getIdUsuario());
        nuevaSesion.setAttribute("clienteId", usuario.getCliente().getIdCliente());
        nuevaSesion.setAttribute("clienteNombre", usuario.getCliente().getNombreCompleto());
        nuevaSesion.setAttribute("username", usuario.getUsername());
        nuevaSesion.setAttribute("rol", usuario.getRol());
        CsrfUtil.obtenerOGenerarToken(nuevaSesion);

        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}
