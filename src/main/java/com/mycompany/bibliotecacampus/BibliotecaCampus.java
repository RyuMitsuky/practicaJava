package com.mycompany.bibliotecacampus;

import com.mycompany.bibliotecacampus.controladores.Conexion;
import java.sql.Connection;

public class BibliotecaCampus {

    public static void main(String[] args) {
        Conexion con = new Conexion();
        Connection c = con.conectar();

        if (c != null) {
            System.out.println("Todo OK");
        } else {
            System.out.println("Falló");
        }
    }
}
