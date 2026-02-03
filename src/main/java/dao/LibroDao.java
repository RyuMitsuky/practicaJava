package com.mycompany.bibliotecacampus.dao;

import com.mycompany.bibliotecacampus.controladores.Conexion;
import com.mycompany.bibliotecacampus.modelos.Libro;
import java.sql.Connection;

public class LibroDAO {

    private Connection conn;

    public LibroDAO() {
        conn = new Conexion().conectar();
    }

}
