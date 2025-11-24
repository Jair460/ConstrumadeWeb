<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.construmade.servicios.Servicio" %>
<html>
<head>
    <title>Solicitudes registradas</title>
</head>
<body>
<h2>Solicitudes registradas</h2>

<p style="color:green;"><%= request.getAttribute("mensaje") != null ? request.getAttribute("mensaje") : "" %></p>

<%
    List<Servicio> servicios = (List<Servicio>) request.getAttribute("servicios");
    if (servicios == null || servicios.isEmpty()) {
%>
    <p>No hay solicitudes registradas.</p>
<%
    } else {
%>
    <table border="1" cellspacing="0" cellpadding="6">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Documento</th>
            <th>Correo</th>
            <th>Teléfono</th>
            <th>Tipo</th>
            <th>Descripción</th>
            <th>Fecha</th>
        </tr>
        <%
            for (Servicio s : servicios) {
        %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getNombreCliente() %></td>
            <td><%= s.getDocumento() %></td>
            <td><%= s.getCorreo() %></td>
            <td><%= s.getTelefono() %></td>
            <td><%= s.getTipoSolicitud() %></td>
            <td><%= s.getDescripcion() %></td>
            <td><%= s.getFecha() %></td>
        </tr>
        <% } %>
    </table>
<% } %>

<br><a href="servicios.jsp">Volver</a>
</body>
</html>



