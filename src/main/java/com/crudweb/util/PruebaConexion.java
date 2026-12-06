package com.crudweb.util;

import java.sql.Connection;

public class PruebaConexion {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection()) {
            System.out.println("Conexión exitosa a: " + con.getCatalog());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}