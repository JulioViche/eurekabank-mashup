<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Comprobante de pago QR - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card receipt-card">
        <h2 style="text-align:center;">COMPROBANTE DE PAGO QR</h2>
        <p style="text-align:center;">
            <span class="badge ${pago.estado == 'CONFIRMADO' ? 'badge-ok' : 'badge-warn'}">
                <c:out value="${pago.estado}" />
            </span>
        </p>

        <div class="receipt-amount">
            <c:out value="${pago.moneda}" /> <c:out value="${pago.importe}" />
        </div>

        <table>
            <tbody>
            <tr>
                <th>Institución</th>
                <td>EurekaBank</td>
            </tr>
            <tr>
                <th>Referencia</th>
                <td><code><c:out value="${pago.referencia}" /></code></td>
            </tr>
            <tr>
                <th>Cliente</th>
                <td><c:out value="${pago.cliente.nombreCompleto}" /></td>
            </tr>
            <tr>
                <th>Cuenta de origen</th>
                <td><c:out value="${pago.cuentaOrigen.numeroCuenta}" /></td>
            </tr>
            <tr>
                <th>Establecimiento</th>
                <td><c:out value="${pago.establecimiento.nombre}" /></td>
            </tr>
            <tr>
                <th>Tipo de operación</th>
                <td>Pago QR</td>
            </tr>
            <tr>
                <th>Fecha</th>
                <td><c:out value="${pago.fechaPago}" /></td>
            </tr>
            </tbody>
        </table>

        <div style="margin-top:16px; display:flex; gap:10px; justify-content:center;">
            <a class="btn" href="${pageContext.request.contextPath}/pagos/historial">Ir al historial</a>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/pago-qr">Nuevo pago QR</a>
        </div>
    </section>
</div>
</body>
</html>
