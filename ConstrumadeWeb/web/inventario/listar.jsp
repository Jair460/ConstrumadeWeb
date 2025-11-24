<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.construmade.inventario.Inventario" %>
<html>
<head>
    <title>Inventario</title>
</head>
<body>
    <h2>Inventario</h2>

    <p style="color:green;"><%= request.getAttribute("mensaje") != null ? request.getAttribute("mensaje") : "" %></p>

    <%
        List<Inventario> productos = (List<Inventario>) request.getAttribute("productos");
        if (productos == null || productos.isEmpty()) {
    %>
        <p>No hay productos registrados.</p>
    <%
        } else {
    %>
        <table border="1">
            <tr>
                <th>Nombre</th>
                <th>Código</th>
                <th>Descripción</th>
                <th>Cantidad</th>
                <th>Precio</th>
            </tr>
            <%
                for (Inventario p : productos) {
            %>
            <tr>
                <td><%= p.getNombre() %></td>
                <td><%= p.getCodigo() %></td>
                <td><%= p.getDescripcion() %></td>
                <td><%= p.getCantidad() %></td>
                <td><%= p.getPrecio() %></td>
            </tr>
            <% } %>
        </table>
    <% } %>

    <br><a href="inventario.jsp">Volver</a>
</body>
</html>

