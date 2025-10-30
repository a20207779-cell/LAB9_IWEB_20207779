package org.example.lab9_productos.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/lab9_productos";
    private static final String USER = "root"; // cambia si tu usuario de MySQL es distinto
    private static final String PASSWORD = ""; // coloca tu contraseña de MySQL si tienes

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Carga el driver de MySQL
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
