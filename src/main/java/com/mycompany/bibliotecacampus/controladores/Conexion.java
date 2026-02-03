package com.mycompany.bibliotecacampus.controladores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public Connection conectar() {
        Connection c = null;
        try {
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Biblioteca?useSSL=false&serverTimezone=UTC",
                "campus2023",
                "campus2023"
            );
            System.out.println("Conexión exitosa");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return c;
    }
}
