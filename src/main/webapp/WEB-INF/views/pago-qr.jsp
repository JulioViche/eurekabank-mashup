<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pagos QR - EurekaBank</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
    <script src="https://unpkg.com/html5-qrcode@2.3.8/html5-qrcode.min.js"></script>
</head>
<body>
<div class="container">
    <%@ include file="/WEB-INF/views/fragments/nav.jspf" %>

    <section class="card">
        <h2>Escanear código QR</h2>
        <p class="muted">Coloque el código QR del establecimiento frente a la cámara de su dispositivo o ingrese el token manualmente.</p>

        <div id="reader" style="max-width:400px;"></div>
        <p id="mensaje" class="alert alert-info" role="status" style="display:none;"></p>

        <hr>
        <h3>Introducir código manualmente</h3>
        <form id="formManual">
            <label for="tokenManual">Token del establecimiento (UUID o cadena EUREKABANK|PAY|...):</label>
            <input type="text" id="tokenManual" placeholder="Ej. a3f15d8e-9a21-4e72-8d51-3c7f6b2a91d0" required>
            <button type="submit">Buscar establecimiento</button>
        </form>
    </section>

    <c:if test="${sessionScope.rol == 'ADMIN' && not empty establecimientos}">
        <section class="card">
            <h3>Emitir código QR</h3>
            <form method="post" action="${pageContext.request.contextPath}/pago-qr">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <label for="idEstablecimiento">Establecimiento</label>
                <select name="idEstablecimiento" id="idEstablecimiento" required>
                    <c:forEach var="comercio" items="${establecimientos}">
                        <option value="${comercio.idEstablecimiento}"><c:out value="${comercio.nombre}" /></option>
                    </c:forEach>
                </select>
                <button type="submit">Emitir código</button>
            </form>
        </section>
    </c:if>

    <c:if test="${sessionScope.rol == 'ADMIN' && not empty qrsActivos}">
        <section class="card">
            <h3>Códigos QR activos (Vista Administrador)</h3>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Establecimiento</th>
                    <th>Token</th>
                    <th>Imagen PNG</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="qr" items="${qrsActivos}">
                    <tr>
                        <td><c:out value="${qr.idQR}" /></td>
                        <td><c:out value="${qr.establecimiento.nombre}" /></td>
                        <td><code><c:out value="${qr.token}" /></code></td>
                        <td>
                            <a class="btn" target="_blank"
                               href="${pageContext.request.contextPath}/qr/imagen?id=${qr.idQR}">
                                Ver QR
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </section>
    </c:if>
</div>

<script>
const baseUrl = "${pageContext.request.contextPath}";

function mostrarErrorQR(texto) {
    const msg = document.getElementById("mensaje");
    msg.textContent = texto;
    msg.className = "alert alert-error";
    msg.style.display = "block";
}

function procesarQR(contenido) {
    const limpio = (contenido || "").trim();
    const partes = limpio.split("|");
    if (partes.length !== 3 || partes[0] !== "EUREKABANK" || partes[1] !== "PAY") {
        mostrarErrorQR("Código QR no válido para EurekaBank.");
        return;
    }
    const token = partes[2].trim();
    window.location.href = baseUrl + "/pago/qr?token=" + encodeURIComponent(token);
}

if (typeof Html5QrcodeScanner !== "undefined") {
    const scanner = new Html5QrcodeScanner("reader", {
        fps: 10,
        qrbox: { width: 250, height: 250 }
    });
    scanner.render(
        (decodedText) => {
            scanner.clear().catch(() => {});
            procesarQR(decodedText);
        },
        () => {}
    );
}

document.getElementById("formManual").addEventListener("submit", function (e) {
    e.preventDefault();
    const entrada = document.getElementById("tokenManual").value.trim();
    if (entrada.startsWith("EUREKABANK|PAY|")) {
        procesarQR(entrada);
    } else {
        procesarQR("EUREKABANK|PAY|" + entrada);
    }
});
</script>
</body>
</html>
