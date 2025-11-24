<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registrar Cliente</title>
</head>
<body>
    <h2>Registrar Cliente</h2>

    <form action="../clientes" method="post">
        <label>Nombre:</label>
        <input type="text" name="nombre" required><br><br>

        <label>Documento:</label>
        <input type="text" name="documento" required><br><br>

        <label>Correo:</label>
        <input type="email" name="correo"><br><br>

        <label>Teléfono:</label>
        <input type="text" name="telefono"><br><br>

        <label>Dirección:</label>
        <input type="text" name="direccion"><br><br>

        <label>Ciudad:</label>
        <input type="text" name="ciudad"><br><br>

        <input type="submit" value="Registrar">
    </form>
</body>
</html>







