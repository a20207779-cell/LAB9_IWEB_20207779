package org.example.lab9_productos.daos;


import org.example.lab9_productos.beans.Usuario;
import org.example.lab9_productos.utils.DBConnection;

import java.sql.*;

public class UsuarioDAO {

    public Usuario obtenerUsuarioPorEmail(String email) {
        Usuario usuario = null;
        String sql = "SELECT * FROM usuario WHERE email = ? AND estado = 'ACTIVO'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombres"));
                usuario.setCorreo(rs.getString("email"));
                usuario.setPassword(rs.getString("password_hash"));
                usuario.setRol("usuario"); // puedes ajustar si tienes un campo rol
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuario;
    }

    public boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombres, apellidos, email, password_hash, estado) VALUES (?, ?, ?, ?, 'ACTIVO')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {


            String hash = org.example.lab9_productos.utils.HashUtil.hashPassword(usuario.getPassword());
            ps.setString(1, usuario.getNombre());
            ps.setString(2, ""); // si no tienes apellidos en tu bean
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
