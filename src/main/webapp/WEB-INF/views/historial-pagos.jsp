<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Historial de pagos QR - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Historial de pagos QR</h2>

        <c:if test="${param.anulacion == 'exito'}">
            <div class="alert alert-success" role="status">Pago anulado y saldo revertido correctamente.</div>
        </c:if>
        <c:if test="${param.anulacion == 'error'}">
            <div class="alert alert-error" role="alert"><c:out value="${param.mensaje}" /></div>
        </c:if>

        <table>
            <thead>
            <tr>
                <th>Referencia</th>
                <th>Establecimiento</th>
                <th>Cuenta origen</th>
                <th>Importe</th>
                <th>Moneda</th>
                <th>Fecha</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="p" items="${pagos}">
                <tr>
                    <td><code><c:out value="${p.referencia}" /></code></td>
                    <td><c:out value="${p.establecimiento.nombre}" /></td>
                    <td><c:out value="${p.cuentaOrigen.numeroCuenta}" /></td>
                    <td><c:out value="${p.importe}" /></td>
                    <td><c:out value="${p.moneda}" /></td>
                    <td><c:out value="${p.fechaPago}" /></td>
                    <td>
                        <span class="badge ${p.estado == 'CONFIRMADO' ? 'badge-ok' : 'badge-warn'}">
                            <c:out value="${p.estado}" />
                        </span>
                    </td>
                    <td>
                        <a class="btn" href="${pageContext.request.contextPath}/pago/comprobante?referencia=${p.referencia}">
                            Comprobante
                        </a>
                        <c:if test="${p.estado == 'CONFIRMADO'}">
                            <form class="inline-form" method="POST" action="${pageContext.request.contextPath}/pago/anular">
                                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                                <input type="hidden" name="referencia" value="<c:out value='${p.referencia}' />">
                                <button type="submit" class="btn-danger"
                                        onclick="return confirm('¿Desea anular este pago y revertir el monto?');">
                                    Anular
                                </button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty pagos}">
                <tr>
                    <td colspan="8" class="muted">No ha realizado pagos mediante código QR todavía.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </section>
</div>
</body>
</html>
