<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Confirmar pago QR - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Establecimiento receptor</h2>
        <h3><c:out value="${establecimiento.nombre}" /></h3>
        <p><strong>RUC:</strong> <c:out value="${establecimiento.ruc}" /></p>
        <p><strong>Dirección:</strong> <c:out value="${establecimiento.direccion}" /></p>
        <hr>

        <h2>Datos de la operación</h2>
        <c:choose>
            <c:when test="${empty cuentas}">
                <div class="alert alert-error" role="alert">No dispone de cuentas activas para realizar el pago.</div>
            </c:when>
            <c:otherwise>
                <form method="POST" action="${pageContext.request.contextPath}/pago/confirmar">
                    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                    <input type="hidden" name="token" value="<c:out value='${token}' />">
                    <input type="hidden" name="claveIdempotencia" value="<c:out value='${claveIdempotencia}' />">

                    <label for="idCuenta">Cuenta de origen:</label>
                    <select id="idCuenta" name="idCuenta" required>
                        <c:forEach var="cuenta" items="${cuentas}">
                            <option value="${cuenta.idCuenta}">
                                <c:out value="${cuenta.numeroCuenta}" /> - <c:out value="${cuenta.moneda}" /> - <c:out value="${cuenta.saldo}" />
                            </option>
                        </c:forEach>
                    </select>

                    <label for="importe">Importe del pago (USD):</label>
                    <input type="number" id="importe" name="importe" min="0.01" max="9999999999999.99" step="0.01" required>

                    <p class="muted">Revise el establecimiento y el importe antes de confirmar el débito.</p>
                    <button type="submit">Confirmar pago</button>
                    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/pago-qr">Cancelar</a>
                </form>
            </c:otherwise>
        </c:choose>
    </section>
</div>
</body>
</html>
