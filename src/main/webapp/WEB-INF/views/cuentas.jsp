<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mis cuentas - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Mis cuentas bancarias</h2>

        <c:if test="${param.resultado == 'exito'}">
            <div class="alert alert-success" role="status">Operación ejecutada correctamente.</div>
        </c:if>
        <c:if test="${param.resultado == 'error'}">
            <div class="alert alert-error" role="alert">No se pudo completar la operación solicitada.</div>
        </c:if>

        <table>
            <thead>
            <tr>
                <th>Número</th>
                <th>Tipo</th>
                <th>Saldo</th>
                <th>Moneda</th>
                <th>Estado</th>
                <th>Acciones</th>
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
                    <td>
                        <a class="btn" href="${pageContext.request.contextPath}/movimientos?idCuenta=${cuenta.idCuenta}">
                            Ver movimientos / Operar
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </section>
</div>
</body>
</html>
