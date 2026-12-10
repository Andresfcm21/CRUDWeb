<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>CRUDWeb</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f2f2; text-align: center; padding-top: 80px; }
        a { display: inline-block; margin: 8px; padding: 10px 20px; background: #2d6cdf; color: #fff; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
    <h1>CRUDWeb</h1>
    <p>Registro de clientes y solicitudes</p>
    <a href="${pageContext.request.contextPath}/login">Iniciar sesión</a>
    <a href="${pageContext.request.contextPath}/registro">Registrarse</a>
</body>
</html>