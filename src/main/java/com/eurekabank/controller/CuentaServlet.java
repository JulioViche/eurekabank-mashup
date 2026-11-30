package com.eurekabank.controller;

import com.eurekabank.model.Cuenta;
import com.eurekabank.service.CuentaService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Controlador para listar cuentas bancarias y saldos del cliente autenticado (RF03, RF04).
 */
@WebServlet("/cuentas")
public class CuentaServlet extends HttpServlet {

    private final CuentaService cuentaService = new CuentaService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        Long clienteId = ServletHelper.getClienteId(request);
        List<Cuenta> cuentas = cuentaService.listarPorCliente(clienteId);
        request.setAttribute("cuentas", cuentas);
        ServletHelper.forward(request, response, "cuentas.jsp");
    }
}
