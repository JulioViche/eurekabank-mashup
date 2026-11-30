<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mis cuentas · EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="app-shell">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <main class="app-main" id="contenido" tabindex="-1">
        <header class="page-heading page-heading-actions">
            <div>
                <h1>Mis cuentas</h1>
                <p>Revisa tus saldos y consulta los movimientos de cada cuenta.</p>
            </div>
            <%@ include file="/WEB-INF/views/fragments/balance-toggle.jspf" %>
        </header>

        <c:if test="${param.resultado == 'exito'}">
            <div class="alert alert-success" role="status">Operación ejecutada correctamente.</div>
        </c:if>
        <c:if test="${param.resultado == 'error'}">
            <div class="alert alert-error" role="alert">No se pudo completar la operación solicitada.</div>
        </c:if>

        <%@ include file="/WEB-INF/views/fragments/account-cards.jspf" %>
    </main>
</div>
</body>
</html>
