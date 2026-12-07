package com.crudweb.dao;

import com.crudweb.model.AuthUsuario;
import com.crudweb.model.Cliente;
import com.crudweb.util.ClaveUtil;

/**
 * Prueba manual de ClienteDAO: crear, restriccion UNIQUE y eliminar.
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

            // 2. Crear de nuevo el mismo cliente (debe fallar por la restriccion UNIQUE)
            try {
                clienteDAO.crear(new Cliente(0, usuario.getIdUsuario(), "CC", "1000000001",
                        "Ana", "Repetida", null, null));
                System.out.println("2. ERROR: se creo un cliente duplicado");
            } catch (Exception e) {
                System.out.println("2. Rechazado correctamente: " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Limpieza: primero el cliente, luego el usuario
            try {
                if (cliente.getIdCliente() > 0) {
                    System.out.println("3. Cliente eliminado: " + clienteDAO.eliminar(cliente));
                }
                if (usuario.getIdUsuario() > 0) {
                    System.out.println("4. Usuario eliminado: " + usuarioDAO.eliminar(usuario));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
