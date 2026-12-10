<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f4f7; }
        .caja { width: 320px; margin: 60px auto; padding: 24px; background: #fff;
                border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.15); }
        h1 { font-size: 22px; text-align: center; }
        label { display: block; margin-top: 12px; }
        input { width: 100%; padding: 8px; margin-top: 4px; box-sizing: border-box; }
        button { width: 100%; margin-top: 18px; padding: 10px; background: #2d6cdf;
                 color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        .error { color: #c0392b; margin-top: 12px; }
        .enlace { text-align: center; margin-top: 16px; font-size: 14px; }
    </style>
</head>
<body>
    <div class="caja">
        <h1>Registro</h1>

        <c:if test="${not empty error}">
            <p class="error"><c:out value="${error}"/></p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/registro">
            <label>Correo
                <input type="email" name="correo" value="<c:out value='${correo}'/>" required>
            </label>
            <label>Clave
                <input type="password" name="clave" required>
            </label>
            <label>Confirmar clave
                <input type="password" name="confirmar" required>
            </label>
            <button type="submit">Registrarme</button>
        </form>

        <p class="enlace">¿Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login">Inicia sesión</a></p>
    </div>
</body>
</html>
