package org.example.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/mundial_simulador";
    private static final String USER = "root";
    private static final String PASS = "";

    // El método debe devolver un objeto Connection, NO un objeto Conexion
    public static Connection obtenerConexion() throws SQLException {
        try {
            // Quitamos el cast (Conexion) porque DriverManager devuelve Connection
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
            throw e;
        }
    }
}
