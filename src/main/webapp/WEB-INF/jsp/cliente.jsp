<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Mis datos</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f4f7; }
        .caja { width: 380px; margin: 40px auto; padding: 24px; background: #fff;
                border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.15); }
        h1 { font-size: 22px; text-align: center; }
        label { display: block; margin-top: 12px; }
        input, select { width: 100%; padding: 8px; margin-top: 4px; box-sizing: border-box; }
        button { width: 100%; margin-top: 18px; padding: 10px; background: #2d6cdf;
                 color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        button.peligro { background: #c0392b; }
        button.gris { background: #6b7280; }
        .error { color: #c0392b; margin-top: 12px; }
        .ok { color: #1e8449; margin-top: 12px; }
        .enlace { text-align: center; margin-top: 16px; font-size: 14px; }
        hr { margin-top: 24px; border: none; border-top: 1px solid #ddd; }
    </style>
</head>
<body>
    <div class="caja">
        <h1>Mis datos</h1>
        <p class="enlace">Sesión: <c:out value="${sessionScope.usuario.correo}"/></p>

        <c:if test="${not empty mensaje}">
            <p class="ok"><c:out value="${mensaje}"/></p>
        </c:if>
        <c:if test="${not empty error}">
            <p class="error"><c:out value="${error}"/></p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/cliente">
            <label>Tipo de documento
                <select name="tipoDocumento" required>
                    <option value="">Seleccione...</option>
                    <option value="CC" ${cliente.tipoDocumentoIdentidad == 'CC' ? 'selected' : ''}>Cédula de ciudadanía</option>
                    <option value="CE" ${cliente.tipoDocumentoIdentidad == 'CE' ? 'selected' : ''}>Cédula de extranjería</option>
                    <option value="PA" ${cliente.tipoDocumentoIdentidad == 'PA' ? 'selected' : ''}>Pasaporte</option>
                </select>
            </label>
            <label>Número de documento
                <input type="text" name="numeroDocumento" maxlength="30"
                       value="<c:out value='${cliente.numeroDocumentoIdentidad}'/>" required>
            </label>
            <label>Nombres
                <input type="text" name="nombres" maxlength="100"
                       value="<c:out value='${cliente.nombres}'/>" required>
            </label>
            <label>Apellidos
                <input type="text" name="apellidos" maxlength="100"
                       value="<c:out value='${cliente.apellidos}'/>" required>
            </label>
            <label>Teléfono (opcional)
                <input type="text" name="telefono" maxlength="20"
                       value="<c:out value='${cliente.telefono}'/>">
            </label>
            <label>Correo de contacto (opcional)
                <input type="email" name="correoContacto" maxlength="320"
                       value="<c:out value='${cliente.correoContacto}'/>">
            </label>

            <button type="submit" name="accion" value="guardar">Guardar</button>

            <hr>
            <button type="submit" name="accion" value="eliminar" class="peligro" formnovalidate
                    onclick="return confirm('¿Eliminar tu cuenta y todos tus datos?');">Eliminar mi cuenta</button>
        </form>

        <c:if test="${not empty sessionScope.cliente}">
            <p class="enlace"><a href="${pageContext.request.contextPath}/solicitudes">Ir a mis solicitudes</a></p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/logout">
            <button type="submit" class="gris">Cerrar sesión</button>
        </form>
    </div>
</body>
</html>
