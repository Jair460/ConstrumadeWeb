<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.construmade.accesos.Acceso" %>
<html>
<head>
    <title>CONTROL DE ACCESOS</title>
</head>
<body>
    <h2>CONTROL DE ACCESOS</h2>

    <!-- Formulario de registro -->
    <form action="${pageContext.request.contextPath}/accesos" method="post">
        <input type="hidden" name="accion" value="guardar" />

        <label>Nombre completo:</label><br>
        <input type="text" name="nombre" required><br><br>

        <label>CC:</label><br>
        <input type="text" name="cc" required><br><br>

        <label>Perfil:</label><br>
        <select name="perfil" required>
            <option value="">Seleccione</option>
            <option value="Administrador">Administrador</option>
            <option value="Operador">Operador</option>
            <option value="Consulta">Consulta</option>
        </select><br><br>

        <button type="submit">Guardar</button>
        <a href="${pageContext.request.contextPath}/accesos?accion=listar"><button type="button">Regresar</button></a>
        <button type="reset">Cancelar</button>
    </form>

    <hr>

    <!-- Tabla de funcionarios -->
    <h3>Lista de funcionarios</h3>
    <table border="1">
        <tr>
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


