package org.example.lab9_productos.controllers;

import org.example.lab9_productos.beans.Producto;
import org.example.lab9_productos.daos.ProductoDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductoController extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list" -> {
                List<Producto> productos = productoDAO.listarProductos();
                request.setAttribute("productos", productos);
                request.getRequestDispatcher("productos.jsp").forward(request, response);
            }
            case "crear" -> request.getRequestDispatcher("crear_producto.jsp").forward(request, response);
            default -> response.sendRedirect("productos");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        int idCategoria = Integer.parseInt(request.getParameter("id_categoria"));

        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        p.setStock(stock);

        productoDAO.crearProducto(p, idCategoria);

        response.sendRedirect("productos");
    }
}
