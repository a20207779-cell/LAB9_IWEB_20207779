<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.lab9_productos.beans.Producto" %>
<html>
<head>
    <title>Productos</title>
</head>
<body>
<jsp:include page="includes/navbar.jsp"/>
<h2>Lista de Productos</h2>
<table border="1">
    <tr><th>ID</th><th>Nombre</th><th>Precio</th><th>Acciones</th></tr>
    <%
        List<Producto> productos = (List<Producto>) request.getAttribute("productos");
        if (productos != null) {
            for (Producto p : productos) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNombre() %></td>
        <td><%= p.getPrecio() %></td>
        <td>
            <form action="carrito" method="post">
                <input type="hidden" name="idProducto" value="<%= p.getId() %>">
                <input type="number" name="cantidad" value="1" min="1">
                <button type="submit">Agregar al carrito</button>
            </form>
        </td>
    </tr>
    <% } } %>
</table>
</body>
</html>
