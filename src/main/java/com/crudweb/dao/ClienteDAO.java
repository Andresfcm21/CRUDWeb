package com.crudweb.dao;

import com.crudweb.model.Cliente;
import com.crudweb.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ClienteDAO {

    /* metodo para crear un cliente */

    public void crear(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente (id_usuario, tipo_documento_identidad, "
                + "numero_documento_identidad, nombres, apellidos, telefono, correo_contacto) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setLong(1, cliente.getIdUsuario());
            pstmt.setString(2, cliente.getTipoDocumentoIdentidad());
            pstmt.setString(3, cliente.getNumeroDocumentoIdentidad());
            pstmt.setString(4, cliente.getNombres());
            pstmt.setString(5, cliente.getApellidos());
            pstmt.setString(6, cliente.getTelefono());
            pstmt.setString(7, cliente.getCorreoContacto());

            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setIdCliente(rs.getLong(1));
                }
            }
        }
    }

    /* metodo para eliminar un cliente por su id_cliente */

    public boolean eliminar(Cliente cliente) throws SQLException {

        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, cliente.getIdCliente());
            return pstmt.executeUpdate() > 0;
        }
    }

    /* metodo para actualizar los datos de un cliente  */

    public boolean actualizar(Cliente cliente) throws SQLException {

        String sql = "UPDATE cliente SET tipo_documento_identidad = ?, "
                + "numero_documento_identidad = ?, nombres = ?, apellidos = ?, "
                + "telefono = ?, correo_contacto = ? WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cliente.getTipoDocumentoIdentidad());
            pstmt.setString(2, cliente.getNumeroDocumentoIdentidad());
            pstmt.setString(3, cliente.getNombres());
            pstmt.setString(4, cliente.getApellidos());
            pstmt.setString(5, cliente.getTelefono());
            pstmt.setString(6, cliente.getCorreoContacto());
            pstmt.setLong(7, cliente.getIdCliente());

            return pstmt.executeUpdate() > 0;
        }
    }

    /* metodo para buscar el cliente de un usuario */

    public Cliente buscarPorUsuario(long idUsuario) throws SQLException {

        String sql = "SELECT id_cliente, id_usuario, tipo_documento_identidad, "
                + "numero_documento_identidad, nombres, apellidos, telefono, correo_contacto "
                + "FROM cliente WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, idUsuario);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getLong("id_cliente"),
                            rs.getLong("id_usuario"),
                            rs.getString("tipo_documento_identidad"),
                            rs.getString("numero_documento_identidad"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("correo_contacto"));
                }
            }
        }
        return null;
    }
}
