package com.eurekabank.controller;

import com.eurekabank.service.QRService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Controlador que muestra la interfaz de escaneo y lectura manual de codigos QR (RF13).
 */
@WebServlet("/pago-qr")
public class MostrarPagoQRServlet extends HttpServlet {

    private final QRService qrService = new QRService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && "ADMIN".equals(session.getAttribute("rol"))) {
            request.setAttribute("qrsActivos", qrService.listarActivos());
        }
        ServletHelper.forward(request, response, "pago-qr.jsp");
    }
}
