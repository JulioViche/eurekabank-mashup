<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EurekaBank - Localizar agencias</title>
    <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/mapa.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <div class="map-layout">
        <section class="panel">
            <h3>Localización de agencias</h3>

            <button type="button" id="btnUbicacion">Obtener mi ubicación actual</button>
            <button type="button" id="btnUbicacionMapa" class="btn-secondary">Marcar ubicación en el mapa</button>
            <p id="estadoUbicacion" class="muted">Esperando ubicación del cliente...</p>

            <div class="manual-coords">
                <label>Ubicación manual (latitud / longitud):</label>
                <div class="form-grid">
                    <input type="number" id="latManual" step="0.000001" placeholder="Latitud (-0.180653)">
                    <input type="number" id="lngManual" step="0.000001" placeholder="Longitud (-78.467834)">
                </div>
                <button type="button" id="btnAplicarManual" class="btn-secondary">Aplicar coordenadas</button>
            </div>

            <label for="agencia">Seleccione una agencia:</label>
            <select id="agencia">
                <option value="">Seleccione una agencia</option>
            </select>

            <label for="criterio">Criterio para seleccionar la ruta:</label>
            <select id="criterio">
                <option value="tiempo">Ruta más rápida</option>
                <option value="distancia">Ruta más corta</option>
                <option value="equilibrada">Ruta equilibrada</option>
            </select>

            <button type="button" id="btnRutas">Calcular rutas</button>

            <div id="datosAgencia" class="agencia-box"></div>

            <h3>Rutas disponibles</h3>
            <div id="resultadosRutas"></div>
        </section>

        <section class="mapa">
            <div id="map"></div>
        </section>
    </div>
</div>

<script>
window.EUREKA_BASE_URL = "${pageContext.request.contextPath}";
</script>
<script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
<script src="${pageContext.request.contextPath}/js/mapa.js"></script>
</body>
</html>
