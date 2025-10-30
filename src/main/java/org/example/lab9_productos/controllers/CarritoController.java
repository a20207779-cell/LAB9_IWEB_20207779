package org.example.lab9_productos.controllers;


import org.example.lab9_productos.beans.CarritoItem;
import org.example.lab9_productos.beans.Usuario;
import org.example.lab9_productos.daos.CarritoDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class CarritoController extends HttpServlet {

    private final CarritoDAO carritoDAO = new CarritoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        List<CarritoItem> carrito = carritoDAO.listarCarrito(usuario.getId());

        request.setAttribute("carrito", carrito);
        request.getRequestDispatcher("carrito.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        int idProducto = Integer.parseInt(request.getParameter("id_producto"));

        carritoDAO.agregarProducto(usuario.getId(), idProducto);
        response.sendRedirect("carrito");
    }
}

