package com.eurekabank.controller;

import com.eurekabank.dto.AgenciaDTO;
import com.eurekabank.service.AgenciaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Endpoint REST JSON que entrega las agencias activas validadas para Leaflet/OSRM.
 */
@WebServlet("/api/agencias")
public class AgenciaServlet extends HttpServlet {

    private final AgenciaService agenciaService = new AgenciaService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            List<AgenciaDTO> agencias = agenciaService.obtenerAgenciasDisponibles();
            response.setStatus(HttpServletResponse.SC_OK);
            objectMapper.writeValue(response.getWriter(), agencias);
        } catch (Exception e) {
            getServletContext().log("Error al consultar agencias", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"No fue posible consultar las agencias\"}");
        }
    }
}
