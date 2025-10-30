package org.example.lab9_productos.controllers;



import org.example.lab9_productos.beans.Usuario;
import org.example.lab9_productos.daos.UsuarioDAO;
import org.example.lab9_productos.utils.HashUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthController extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("logout".equals(action)) {
            HttpSession session = request.getSession(false);
            if (session != null) session.invalidate();
            response.sendRedirect("login.jsp");
        } else {
            response.sendRedirect("login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== LOGIN DEBUG ===");
        System.out.println("Email recibido: " + request.getParameter("email"));
        System.out.println("Password recibido: " + request.getParameter("password"));

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Usuario usuario = usuarioDAO.obtenerUsuarioPorEmail(email);

        if (usuario != null) {
            String hashedPassword = HashUtil.hashPassword(password);

            if (hashedPassword.equals(usuario.getPassword())) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", usuario);
                response.sendRedirect("productos");
                return;
            }
        }

        request.setAttribute("error", "Correo o contraseña incorrectos");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
