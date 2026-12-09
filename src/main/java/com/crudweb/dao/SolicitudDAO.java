package com.crudweb.dao;
import com.crudweb.model.Cliente;
import com.crudweb.model.Solicitud;
import com.crudweb.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SolicitudDAO {

    public void crear(Solicitud solicitud) throws SQLException{
        String sql = "INSERT INTO solicitud (id_cliente, numero_radicado) values (?, ?)";

        try (Connection conn = ConexionBD.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    
                    pstmt.setLong(1, solicitud.getIdCliente());
                    pstmt.setString(2, solicitud.getNumeroRadicado());
                    pstmt.executeUpdate();
                    
                    try (ResultSet rs = pstmt.getGeneratedKeys()) {
                        if (rs.next()) {
                        solicitud.setIdSolicitud(rs.getLong(1));
                        }
                    }   
        }
    }

    public List<Solicitud> consultarSolicitud (Cliente cliente) throws SQLException{
        List<Solicitud> lista = new ArrayList<>();
        String sql = "SELECT * FROM solicitud WHERE id_cliente = ? ORDER BY id_solicitud DESC";        
        try (Connection conn = ConexionBD.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {                
                pstmt.setLong(1, cliente.getIdCliente());

                try (ResultSet rs = pstmt.executeQuery()) {

                    while (rs.next()) {
                        Solicitud solicitud = new Solicitud();
                        solicitud.setIdSolicitud(rs.getLong("id_solicitud"));
                        solicitud.setIdCliente(rs.getLong("id_cliente"));
                        solicitud.setEstado(rs.getString("estado"));
                        solicitud.setNumeroRadicado(rs.getString("numero_radicado"));
                        solicitud.setFechaCreacion(rs.getTimestamp("fecha_creacion").toLocalDateTime());
                        lista.add(solicitud);
                    }                    
                } 
        } 
        return  lista;
    }    

    /* metodo para eliminar una solicitud. */

    public boolean eliminar(Solicitud solicitud) throws SQLException {

        String sql = "DELETE FROM solicitud WHERE id_solicitud = ? AND id_cliente = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, solicitud.getIdSolicitud());
            pstmt.setLong(2, solicitud.getIdCliente());
            return pstmt.executeUpdate() > 0;
        }
    }

    /* metodo para eliminar todas las solicitudes  */

    public int eliminarPorCliente(Cliente cliente) throws SQLException {

        String sql = "DELETE FROM solicitud WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, cliente.getIdCliente());
            return pstmt.executeUpdate();
        }
    }
}
