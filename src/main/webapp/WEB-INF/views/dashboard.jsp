<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Bienvenido, <c:out value="${cliente.nombreCompleto}" /></h2>
        <p class="muted">Seleccione un servicio bancario o Mashup integrado.</p>

        <c:if test="${not empty cuentas}">
            <h3>Resumen de cuentas</h3>
            <table>
                <thead>
                <tr>
                    <th>Número de cuenta</th>
                    <th>Tipo</th>
                    <th>Saldo</th>
                    <th>Moneda</th>
                    <th>Estado</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="cuenta" items="${cuentas}">
                    <tr>
                        <td><c:out value="${cuenta.numeroCuenta}" /></td>
                        <td><c:out value="${cuenta.tipo}" /></td>
                        <td><c:out value="${cuenta.saldo}" /></td>
                        <td><c:out value="${cuenta.moneda}" /></td>
                        <td>
                            <span class="badge ${cuenta.estado == 'ACTIVA' ? 'badge-ok' : 'badge-warn'}">
                                <c:out value="${cuenta.estado}" />
                            </span>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>
    </section>

    <section class="card">
        <h3>Servicios disponibles</h3>
        <div class="dashboard-grid">
            <a class="service-tile" href="${pageContext.request.contextPath}/cuentas">
                <h3>Mis cuentas</h3>
                <p>Consultar saldos y estado de sus cuentas bancarias.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/movimientos">
                <h3>Movimientos</h3>
                <p>Registrar depósitos, retiros y revisar historial.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/pago-qr">
                <h3>Pagos QR</h3>
                <p>Escanear o ingresar códigos QR de establecimientos afiliados.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/pagos/historial">
                <h3>Historial de pagos</h3>
                <p>Consultar comprobantes electrónicos y anulaciones.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/conversion">
                <h3>Conversión monetaria</h3>
                <p>Consultar tasas externas con Frankfurter API.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/agencias">
                <h3>Localizador de agencias</h3>
                <p>Ubicar agencias en el mapa y calcular la mejor ruta.</p>
            </a>
            <a class="service-tile" href="${pageContext.request.contextPath}/perfil">
                <h3>Mi perfil</h3>
                <p>Consultar datos personales del titular.</p>
            </a>
        </div>
    </section>
</div>
</body>
</html>
