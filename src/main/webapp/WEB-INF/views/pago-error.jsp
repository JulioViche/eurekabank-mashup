<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error en pago QR - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>No se pudo completar el pago QR</h2>
        <div class="alert alert-error" role="alert">
            <c:out value="${mensajeError}" />
        </div>
        <a class="btn" href="${pageContext.request.contextPath}/pago-qr">Volver a Pagos QR</a>
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/dashboard">Ir al dashboard</a>
    </section>
</div>
</body>
</html>
