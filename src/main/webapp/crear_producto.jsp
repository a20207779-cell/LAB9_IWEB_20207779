<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Crear Producto</title>
</head>
<body>
<jsp:include page="includes/navbar.jsp"/>
<h2>Nuevo Producto</h2>
<form action="producto" method="post">
    <label>Nombre:</label>
    <input type="text" name="nombre" required><br>
    <label>Precio:</label>
    <input type="number" step="0.01" name="precio" required><br>
    <button type="submit">Guardar</button>
</form>
</body>
</html>
