<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mi perfil - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Perfil del cliente</h2>
        <table>
            <tbody>
            <tr>
                <th>Identificación</th>
                <td><c:out value="${cliente.identificacion}" /></td>
            </tr>
            <tr>
                <th>Nombre completo</th>
                <td><c:out value="${cliente.nombreCompleto}" /></td>
            </tr>
            <tr>
                <th>Correo electrónico</th>
                <td><c:out value="${cliente.correo}" /></td>
            </tr>
            <tr>
                <th>Teléfono</th>
                <td><c:out value="${cliente.telefono}" /></td>
            </tr>
            <tr>
                <th>Usuario de acceso</th>
                <td><c:out value="${sessionScope.username}" /></td>
            </tr>
            <tr>
                <th>Rol</th>
                <td><c:out value="${sessionScope.rol}" /></td>
            </tr>
            </tbody>
        </table>
    </section>
</div>
</body>
</html>
