<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Solicitud de servicio</title>
</head>
<body>
<h2>Solicitud de servicio</h2>

<form action="../servicios" method="post">
    <label>Nombre del cliente:</label>
    <input type="text" name="nombre_cliente" required><br><br>

    <label>Documento:</label>
    <input type="text" name="documento" required>
    <button type="button">Buscar</button><br><br>

    <label>Correo:</label>
    <input type="email" name="correo"><br><br>

    <label>Teléfono:</label>
    <input type="text" name="telefono"><br><br>

    <label>Tipo de solicitud:</label><br>
    <input type="radio" name="tipo_solicitud" value="Asesoría" required> Asesoría<br>
    <input type="radio" name="tipo_solicitud" value="Venta"> Venta<br><br>

    <label>Describa detalladamente la necesidad del cliente:</label><br>
    <textarea name="descripcion" rows="6" cols="60"></textarea><br><br>

    <input type="submit" value="Enviar">
</form>

</body>
</html>



