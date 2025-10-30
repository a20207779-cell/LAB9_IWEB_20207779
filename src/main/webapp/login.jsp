<%--
  Created by IntelliJ IDEA.
  User: Eva Maria
  Date: 30/10/2025
  Time: 13:28
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Iniciar Sesión</h2>
<form action="auth" method="post">
    <label>Usuario:</label>
    <input type="text" name="email" required><br>
    <label>Contraseña:</label>
    <input type="password" name="password" required><br>
    <button type="submit">Ingresar</button>
</form>

<% String error = (String) request.getAttribute("error");
    if (error != null) { %>
<p style="color:red;"><%= error %></p>
<% } %>
</body>
</html>
