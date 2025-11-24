<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.construmade.accesos.Acceso" %>
<html>
<head>
    <title>Listado de Accesos</title>
</head>
<body>
    <h2>Listado de Funcionarios</h2>

    <a href="${pageContext.request.contextPath}/accesos?accion=nuevo">Registrar nuevo funcionario</a>
    <br><br>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>CC</th>
            <th>Nombre completo</th>
            <th>Perfil</th>
        </tr>
        <%
            List<Acceso> accesos = (List<Acceso>) request.getAttribute("accesos");
            if (accesos != null) {
                for (Acceso a : accesos) {
        %>
        <tr>
            <td><%= a.getId() %></td>
            <td><%= a.getCc() %></td>
            <td><%= a.getNombre() %></td>
            <td><%= a.getPerfil() %></td>
        </tr>
        <%      }
            }
        %>
    </table>
</body>
</html>

