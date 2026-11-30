<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Movimientos - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <c:if test="${param.resultado == 'exito'}">
        <div class="alert alert-success" role="status">Movimiento bancario registrado correctamente.</div>
    </c:if>
    <c:if test="${param.resultado == 'error'}">
        <div class="alert alert-error" role="alert">
            <c:out value="${not empty param.mensaje ? param.mensaje : 'Error al procesar el movimiento'}" />
        </div>
    </c:if>

    <section class="card">
        <h2>Seleccionar cuenta</h2>
        <form method="GET" action="${pageContext.request.contextPath}/movimientos">
            <label for="idCuentaSelector">Cuenta bancaria:</label>
            <select id="idCuentaSelector" name="idCuenta" onchange="this.form.submit()">
                <c:forEach var="c" items="${cuentas}">
                    <option value="${c.idCuenta}" ${cuentaActual != null && cuentaActual.idCuenta == c.idCuenta ? 'selected' : ''}>
                        <c:out value="${c.numeroCuenta}" /> - <c:out value="${c.tipo}" /> (<c:out value="${c.moneda}" /> <c:out value="${c.saldo}" />) [<c:out value="${c.estado}" />]
                    </option>
                </c:forEach>
            </select>
        </form>
    </section>

    <c:if test="${cuentaActual != null}">
        <section class="card">
            <h2>Registrar depósito o retiro</h2>
            <p class="muted">
                Cuenta seleccionada: <strong><c:out value="${cuentaActual.numeroCuenta}" /></strong> —
                Saldo disponible: <strong><c:out value="${cuentaActual.moneda}" /> <c:out value="${cuentaActual.saldo}" /></strong>
            </p>
            <form method="POST" action="${pageContext.request.contextPath}/movimientos">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <input type="hidden" name="idCuenta" value="${cuentaActual.idCuenta}">
                <div class="form-grid">
                    <div>
                        <label for="tipo">Tipo de operación:</label>
                        <select id="tipo" name="tipo" required>
                            <option value="DEPOSITO">Depósito</option>
                            <option value="RETIRO">Retiro</option>
                        </select>
                    </div>
                    <div>
                        <label for="valor">Valor (<c:out value="${cuentaActual.moneda}" />):</label>
                        <input type="number" id="valor" name="valor" min="0.01" step="0.01" required>
                    </div>
                    <div>
                        <label for="descripcion">Descripción:</label>
                        <input type="text" id="descripcion" name="descripcion" maxlength="200" placeholder="Opcional">
                    </div>
                </div>
                <button type="submit">Ejecutar operación</button>
            </form>
        </section>

        <section class="card">
            <h2>Transferir a otra cuenta</h2>
            <form method="POST" action="${pageContext.request.contextPath}/movimientos">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <input type="hidden" name="idCuenta" value="${cuentaActual.idCuenta}">
                <input type="hidden" name="tipo" value="TRANSFERENCIA">
                <label for="cuentaDestino">Número de cuenta de destino:</label>
                <input type="text" id="cuentaDestino" name="cuentaDestino" maxlength="30" required>
                <label for="valorTransferencia">Importe (<c:out value="${cuentaActual.moneda}" />):</label>
                <input type="number" id="valorTransferencia" name="valor" min="0.01" step="0.01" required>
                <button type="submit">Transferir</button>
            </form>
        </section>

        <section class="card">
            <h2>Historial de movimientos</h2>
            <table>
                <thead>
                <tr>
                    <th>Fecha</th>
                    <th>Tipo</th>
                    <th>Descripción</th>
                    <th>Valor</th>
                    <th>Saldo resultante</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="m" items="${movimientos}">
                    <tr>
                        <td><c:out value="${m.fecha}" /></td>
                        <td><c:out value="${m.tipo}" /></td>
                        <td><c:out value="${m.descripcion}" /></td>
                        <td><c:out value="${m.valor}" /></td>
                        <td><c:out value="${m.saldoResultante}" /></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty movimientos}">
                    <tr>
                        <td colspan="5" class="muted">No existen movimientos registrados para esta cuenta.</td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </section>
    </c:if>
</div>
</body>
</html>
