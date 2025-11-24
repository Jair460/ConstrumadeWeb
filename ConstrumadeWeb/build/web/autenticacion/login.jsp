<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Inicio de sesión</title></head>
<body>
<h2>Inicio de sesión</h2>

<p style="color:red;"><%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %></p>
<p style="color:green;"><%= request.getAttribute("mensaje") != null ? request.getAttribute("mensaje") : "" %></p>

<form action="../autenticacion" method="post">
    <label>Usuario:</label>
    <input type="text" name="username" required><br><br>

    <label>Contraseña:</label>
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Ingresar">
</form>
</body>
</html>

