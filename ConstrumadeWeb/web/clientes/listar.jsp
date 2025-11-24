<%@ page import="java.util.*, com.construmade.clientes.Cliente" %>
<html>
<head><title>Lista de Clientes</title></head>
<body>
    <h2>Lista de clientes</h2>

    <p style="color:green;"><%= request.getAttribute("mensaje") %></p>

    <%
        List<Cliente> lista = (List<Cliente>) request.getAttribute("clientes");
        if (lista == null || lista.isEmpty()) {
    %>
        <p>No hay clientes registrados.</p>
    <%
        } else {
    %>
        <table border="1">
            <tr>
                <th>Nombre</th><th>Documento</th><th>Correo</th><th>Teléfono</th><th>Dirección</th><th>Ciudad</th>
            </tr>
            <%
                for (Cliente c : lista) {
            %>
            <tr>
                <td><%= c.getNombre() %></td>
                <td><%= c.getDocumento() %></td>
                <td><%= c.getCorreo() %></td>
                <td><%= c.getTelefono() %></td>
                <td><%= c.getDireccion() %></td>
                <td><%= c.getCiudad() %></td>
            </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>

    <br><a href="clientes.jsp">Volver</a>
</body>
</html>




