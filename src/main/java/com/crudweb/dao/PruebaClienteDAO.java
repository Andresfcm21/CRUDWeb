package com.crudweb.dao;

import com.crudweb.model.AuthUsuario;
import com.crudweb.model.Cliente;
import com.crudweb.util.ClaveUtil;
import com.crudweb.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Prueba manual de ClienteDAO: crear, actualizar, restriccion UNIQUE y eliminar.
 * Crea un usuario temporal y, al terminar, borra el cliente y el usuario.
 */
public class PruebaClienteDAO {

    public static void main(String[] args) {

        AuthUsuarioDAO usuarioDAO = new AuthUsuarioDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        AuthUsuario usuario = new AuthUsuario();
        Cliente cliente = new Cliente();

        try {
            // 0. Preparacion: usuario temporal; crear() deja en el objeto el id generado
            usuario.setCorreo("cliente.prueba@correo.com");
            usuario.setClave(ClaveUtil.hash("abcd"));
            usuarioDAO.crear(usuario);
            System.out.println("0. Usuario temporal: id=" + usuario.getIdUsuario());

            // 1. Crear cliente con el id_usuario obtenido
            cliente.setIdUsuario(usuario.getIdUsuario());
            cliente.setTipoDocumentoIdentidad("CC");
            cliente.setNumeroDocumentoIdentidad("1000000001");
            cliente.setNombres("Ana");
            cliente.setApellidos("Prueba");
            cliente.setTelefono("3001234567");
            cliente.setCorreoContacto("ana.prueba@correo.com");
            clienteDAO.crear(cliente);
            System.out.println("1. Cliente creado: id_cliente=" + cliente.getIdCliente());

            // 2. Actualizar los datos del cliente y comprobar el cambio en la base de datos
            cliente.setNombres("Ana Maria");
            cliente.setTelefono("3109998888");
            cliente.setCorreoContacto("ana.maria@correo.com");
            System.out.println("2. Cliente actualizado: " + clienteDAO.actualizar(cliente));
            System.out.println("   En la base de datos: " + leerCliente(cliente.getIdCliente()));

            // 3. Actualizar un cliente que no existe (no debe modificar nada)
            Cliente inexistente = new Cliente(999999, usuario.getIdUsuario(), "CC", "1000000099",
                    "Sin", "Cliente", null, null);
            System.out.println("3. Actualizar cliente inexistente: " + clienteDAO.actualizar(inexistente));

            // 4. Crear de nuevo el mismo cliente (debe fallar por la restriccion UNIQUE)
            try {
                clienteDAO.crear(new Cliente(0, usuario.getIdUsuario(), "CC", "1000000001",
                        "Ana", "Repetida", null, null));
                System.out.println("4. ERROR: se creo un cliente duplicado");
            } catch (Exception e) {
                System.out.println("4. Rechazado correctamente: " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Limpieza: primero el cliente, luego el usuario
            try {
                if (cliente.getIdCliente() > 0) {
                    System.out.println("5. Cliente eliminado: " + clienteDAO.eliminar(cliente));
                }
                if (usuario.getIdUsuario() > 0) {
                    System.out.println("6. Usuario eliminado: " + usuarioDAO.eliminar(usuario));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* Solo para la prueba: lee de la base de datos los datos que cambia actualizar() */
    private static String leerCliente(long idCliente) throws SQLException {

        String sql = "SELECT nombres, telefono, correo_contacto FROM cliente WHERE id_cliente = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, idCliente);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nombres") + " | " + rs.getString("telefono")
                            + " | " + rs.getString("correo_contacto");
                }
            }
        }
        return "(no encontrado)";
    }
}
