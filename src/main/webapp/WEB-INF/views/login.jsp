<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Acceso EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="login-container">
    <h1>EurekaBank</h1>
    <p class="muted">Acceso seguro al Mashup Web Bancario</p>

    <c:if test="${not empty error}">
        <div class="alert alert-error" role="alert"><c:out value="${error}" /></div>
    </c:if>
    <c:if test="${param.logout == '1'}">
        <div class="alert alert-info" role="status">Sesión cerrada correctamente.</div>
    </c:if>

    <form method="POST" action="${pageContext.request.contextPath}/login">
        <div class="field">
            <label for="username">Usuario:</label>
            <input type="text" id="username" name="username" required autocomplete="username">
        </div>
        <div class="field">
            <label for="password">Contraseña:</label>
            <input type="password" id="password" name="password" required autocomplete="current-password">
        </div>
        <button type="submit">Iniciar sesión</button>
    </form>
</div>
</body>
</html>