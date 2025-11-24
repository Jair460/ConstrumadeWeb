<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Catálogo de Módulos</title>
</head>
<body>
    <h2>Catálogo de Módulos</h2>
    <ul>
        <!-- 👥 Clientes → abre formulario.jsp -->
        <li><a href="${pageContext.request.contextPath}/clientes?accion=nuevo">Clientes</a></li>

        <!-- 📦 Inventario → abre formulario.jsp -->
        <li><a href="${pageContext.request.contextPath}/inventario?accion=nuevo">Inventario</a></li>

        <!-- 📝 Servicios → abre formulario.jsp -->
        <li><a href="${pageContext.request.contextPath}/servicios?accion=nuevo">Servicios</a></li>

        <!-- 🔐 Accesos → abre formulario.jsp -->
        <li><a href="${pageContext.request.contextPath}/accesos?accion=nuevo">Accesos</a></li>
    </ul>
</body>
</html>








