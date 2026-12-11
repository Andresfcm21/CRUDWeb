<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Mis solicitudes</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f4f7; }
        .caja { width: 640px; margin: 40px auto; padding: 24px; background: #fff;
                border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.15); }
        h1 { font-size: 22px; text-align: center; }
        table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        th, td { padding: 8px; border-bottom: 1px solid #ddd; text-align: left; font-size: 14px; }
        th { background: #f2f4f7; }
        button { padding: 8px 14px; background: #2d6cdf; color: #fff; border: none;
                 border-radius: 4px; cursor: pointer; }
        button.peligro { background: #c0392b; padding: 5px 10px; }
        button.gris { background: #6b7280; }
        .ok { color: #1e8449; margin-top: 12px; }
        .vacio { text-align: center; color: #666; margin-top: 16px; }
        .barra { display: flex; justify-content: space-between; align-items: center; margin-top: 8px; }
        .barra form { margin: 0; }
        .enlace { font-size: 14px; }
    </style>
</head>
<body>
    <div class="caja">
        <h1>Mis solicitudes</h1>
        <p class="enlace">
            <c:out value="${sessionScope.cliente.nombres}"/> <c:out value="${sessionScope.cliente.apellidos}"/>
            · <a href="${pageContext.request.contextPath}/cliente">Mis datos</a>
        </p>

        <c:if test="${not empty mensaje}">
            <p class="ok"><c:out value="${mensaje}"/></p>
        </c:if>

        <div class="barra">
            <form method="post" action="${pageContext.request.contextPath}/solicitudes">
                <button type="submit" name="accion" value="crear">Crear solicitud</button>
            </form>
            <form method="post" action="${pageContext.request.contextPath}/logout">
                <button type="submit" class="gris">Cerrar sesión</button>
            </form>
        </div>

        <c:choose>
            <c:when test="${empty solicitudes}">
                <p class="vacio">Aún no tienes solicitudes.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <tr>
                        <th>Radicado</th>
                        <th>Estado</th>
                        <th>Fecha</th>
                        <th></th>
                    </tr>
                    <c:forEach var="s" items="${solicitudes}">
                        <tr>
                            <td><c:out value="${s.numeroRadicado}" default="Pendiente"/></td>
                            <td><c:out value="${s.estado}"/></td>
                            <td><c:out value="${fn:replace(s.fechaCreacion, 'T', ' ')}"/></td>
                            <td>
                                <form method="post" action="${pageContext.request.contextPath}/solicitudes">
                                    <input type="hidden" name="idSolicitud" value="${s.idSolicitud}">
                                    <button type="submit" name="accion" value="eliminar" class="peligro"
                                            onclick="return confirm('¿Eliminar esta solicitud?');">Eliminar</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
