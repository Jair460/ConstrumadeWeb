<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registrar Producto</title>
</head>
<body>
    <h2>Registrar Producto</h2>

    <form action="../inventario" method="post">
        <label>Nombre:</label>
        <input type="text" name="nombre" required><br><br>

        <label>Código:</label>
        <input type="text" name="codigo" required><br><br>

        <label>Descripción:</label>
        <input type="text" name="descripcion"><br><br>

        <label>Cantidad:</label>
        <input type="number" name="cantidad" required><br><br>

        <label>Precio:</label>
        <input type="number" step="0.01" name="precio" required><br><br>

        <input type="submit" value="Registrar">
    </form>
</body>
</html>

