<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.lab9_productos.beans.CarritoItem" %>
<html>
<head>
    <title>Carrito</title>
</head>
<body>
<jsp:include page="includes/navbar.jsp"/>
<h2>Tu Carrito</h2>
<table border="1">
    <tr><th>Producto</th><th>Cantidad</th><th>Precio Total</th></tr>
    <%
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");
        if (carrito != null) {
            for (CarritoItem item : carrito) {
    %>
    <tr>
        <td><%= item.getProducto().getNombre() %></td>
        <td><%= item.getCantidad() %></td>
        <td><%= item.getCantidad() * item.getProducto().getPrecio() %></td>
    </tr>
    <% } } %>
</table>
</body>
</html>
