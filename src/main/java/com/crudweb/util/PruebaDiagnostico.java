package com.crudweb.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PruebaDiagnostico {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection();
                Statement st = con.createStatement()) {

            System.out.println("URL: " + con.getMetaData().getURL());

            try (ResultSet rs = st.executeQuery(
                    "SELECT @@port, @@hostname, @@version, DATABASE()")) {
                rs.next();
                System.out.println("puerto=" + rs.getInt(1) + ", equipo=" + rs.getString(2)
                        + ", version=" + rs.getString(3) + ", bd=" + rs.getString(4));
            }

            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM auth_usuario")) {
                rs.next();
                System.out.println("registros en auth_usuario: " + rs.getInt(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}