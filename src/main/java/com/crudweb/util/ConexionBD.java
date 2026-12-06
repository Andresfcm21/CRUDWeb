package com.crudweb.util;

//import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    public static Connection getConnection() throws SQLException {

        // Lectura de las credenciales desde src/main/resources/db.properties
        Properties config = new Properties();

        try (InputStream archivo = ConexionBD.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (archivo == null) {
                throw new SQLException("No se encontró db.properties en el classpath. "
                        + "Copie db.properties.example y configure usuario y contraseña.");
            }
            config.load(archivo);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer db.properties.", e);
        }


        // Paso 4: inicializar el driver con Class.forName()
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver; revise las dependencias del archivo pom.xml", e);
        }

        String url = config.getProperty("db.url");
        String usuario = config.getProperty("db.user");
        String clave = config.getProperty("db.password");

        // Paso 5: crear la conexión con DriverManager
        return DriverManager.getConnection(url, usuario, clave);
    }
}
