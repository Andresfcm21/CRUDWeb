package com.crudweb.dao;

import com.crudweb.model.AuthUsuario;
import com.crudweb.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AuthUsuarioDAO {

    public void crear(AuthUsuario usuario) throws SQLException {

        String sql = "INSERT INTO auth_usuario (correo, clave) values (?, ?)";

        try (Connection conn = ConexionBD.getConnection(); 
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setString(1, usuario.getCorreo());
                pstmt.setString(2, usuario.getClave());


                pstmt.executeUpdate();

                /*Se crea el id_usuario en MySQL y se inserta en el objeto usuario */

                try (ResultSet rs = pstmt.getGeneratedKeys()){
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getLong(1));
                    }
                }
            
        } 
    }


    public AuthUsuario iniciarSesion(AuthUsuario credenciales) throws SQLException {
        
        String sql = "SELECT id_usuario, correo, fecha_creacion FROM auth_usuario "
                + "WHERE correo = ? AND clave = ?";

        try (Connection conn = ConexionBD.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, credenciales.getCorreo());
            pstmt.setString(2, credenciales.getClave());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    AuthUsuario usuario = new AuthUsuario();
                    usuario.setIdUsuario(rs.getLong("id_usuario"));
                    usuario.setCorreo(rs.getString("correo"));
                    usuario.setFechaCreacion(rs.getTimestamp("fecha_creacion").toLocalDateTime());
                    return usuario;
                }
            }
        }
        return null;
    }



    public boolean eliminar(AuthUsuario usuario) throws SQLException {

        String sql = "DELETE FROM auth_usuario WHERE id_usuario = ?";

        try(Connection conn = ConexionBD.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
                pstmt.setLong(1, usuario.getIdUsuario());

            return pstmt.executeUpdate() > 0;
        }
    }

    
    
}
