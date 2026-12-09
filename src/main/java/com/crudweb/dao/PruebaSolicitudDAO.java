package com.crudweb.dao;

import com.crudweb.model.AuthUsuario;
import com.crudweb.model.Cliente;
import com.crudweb.model.Solicitud;
import com.crudweb.util.ClaveUtil;

import java.util.List;

/**
 * Prueba manual de SolicitudDAO: crear, consultar, eliminar y eliminarPorCliente.
 * Crea un usuario y un cliente temporales y, al terminar, borra todo lo que creo.
 */
public class PruebaSolicitudDAO {

    public static void main(String[] args) {

        AuthUsuarioDAO usuarioDAO = new AuthUsuarioDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        SolicitudDAO solicitudDAO = new SolicitudDAO();
        AuthUsuario usuario = new AuthUsuario();
        Cliente cliente = new Cliente();

        try {
            // 0. Preparacion: usuario temporal
            usuario.setCorreo("solicitud.prueba@correo.com");
            usuario.setClave(ClaveUtil.hash("abcd"));
            usuarioDAO.crear(usuario);
            System.out.println("0. Usuario temporal: id=" + usuario.getIdUsuario());

            // 1. Preparacion: cliente temporal ligado a ese usuario
            cliente.setIdUsuario(usuario.getIdUsuario());
            cliente.setTipoDocumentoIdentidad("CC");
            cliente.setNumeroDocumentoIdentidad("1000000010");
            cliente.setNombres("Luis");
            cliente.setApellidos("Prueba");
            clienteDAO.crear(cliente);
            System.out.println("1. Cliente temporal: id_cliente=" + cliente.getIdCliente());

            // 2. Crear dos solicitudes: una sin radicado (NULL) y otra con radicado
            Solicitud s1 = new Solicitud();
            s1.setIdCliente(cliente.getIdCliente());
            solicitudDAO.crear(s1);
            System.out.println("2. Solicitud 1 creada: id_solicitud=" + s1.getIdSolicitud() + " (sin radicado)");

            Solicitud s2 = new Solicitud();
            s2.setIdCliente(cliente.getIdCliente());
            s2.setNumeroRadicado("RAD-PRUEBA-001");
            solicitudDAO.crear(s2);
            System.out.println("   Solicitud 2 creada: id_solicitud=" + s2.getIdSolicitud() + " (radicado RAD-PRUEBA-001)");

            // 3. Consultar las solicitudes del cliente (la mas reciente primero)
            List<Solicitud> lista = solicitudDAO.consultarSolicitud(cliente);
            System.out.println("3. consultarSolicitud: " + lista.size() + " solicitud(es)");
            mostrar(lista);

            // 4. Un cliente sin solicitudes devuelve una lista vacia (no null)
            Cliente sinSolicitudes = new Cliente();
            sinSolicitudes.setIdCliente(999999);
            System.out.println("4. Cliente sin solicitudes, lista vacia: "
                    + solicitudDAO.consultarSolicitud(sinSolicitudes).isEmpty());

            // 5. Eliminar una solicitud indicando otro cliente (no debe borrar nada)
            Solicitud ajena = new Solicitud();
            ajena.setIdSolicitud(s1.getIdSolicitud());
            ajena.setIdCliente(999999);
            System.out.println("5. Eliminar solicitud de otro cliente: " + solicitudDAO.eliminar(ajena));

            // 6. Eliminar la solicitud 1 con su cliente correcto
            System.out.println("6. Eliminar solicitud propia: " + solicitudDAO.eliminar(s1));
            System.out.println("7. Solicitudes restantes: " + solicitudDAO.consultarSolicitud(cliente).size());

            // 8. Eliminar todas las solicitudes del cliente (cascada)
            System.out.println("8. eliminarPorCliente: " + solicitudDAO.eliminarPorCliente(cliente)
                    + " solicitud(es) eliminada(s)");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Limpieza: primero las solicitudes, luego el cliente y por ultimo el usuario
            try {
                if (cliente.getIdCliente() > 0) {
                    solicitudDAO.eliminarPorCliente(cliente);
                    System.out.println("9. Cliente eliminado: " + clienteDAO.eliminar(cliente));
                }
                if (usuario.getIdUsuario() > 0) {
                    System.out.println("10. Usuario eliminado: " + usuarioDAO.eliminar(usuario));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* Solo para la prueba: imprime las solicitudes de una lista */
    private static void mostrar(List<Solicitud> lista) {
        for (Solicitud s : lista) {
            System.out.println("   id=" + s.getIdSolicitud() + " | " + s.getEstado()
                    + " | radicado=" + s.getNumeroRadicado() + " | " + s.getFechaCreacion());
        }
    }
}
