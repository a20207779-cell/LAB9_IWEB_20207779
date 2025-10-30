package org.example.lab9_productos.daos;


import org.example.lab9_productos.beans.CarritoItem;
import org.example.lab9_productos.beans.Producto;
import org.example.lab9_productos.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarritoDAO {

    public boolean agregarProducto(int idUsuario, int idProducto) {
        String sql = "INSERT INTO carrito_item (id_usuario, id_producto, cantidad) VALUES (?, ?, 1) " +
                "ON DUPLICATE KEY UPDATE cantidad = cantidad + 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setInt(2, idProducto);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<CarritoItem> listarCarrito(int idUsuario) {
        List<CarritoItem> lista = new ArrayList<>();

        String sql = """
            SELECT c.id_item, p.id_producto, p.nombre, p.precio, c.cantidad
            FROM carrito_item c
            INNER JOIN producto p ON c.id_producto = p.id_producto
            WHERE c.id_usuario = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producto producto = new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        "",
                        rs.getDouble("precio"),
                        0
                );
                CarritoItem item = new CarritoItem(producto, rs.getInt("cantidad"));
                lista.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

