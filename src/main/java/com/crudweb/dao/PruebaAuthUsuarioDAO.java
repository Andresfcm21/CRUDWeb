package com.crudweb.dao;

import com.crudweb.model.AuthUsuario;
import com.crudweb.util.ClaveUtil;

/**
 * Prueba manual de AuthUsuarioDAO: registro, inicio de sesion y eliminacion.
 */
public class PruebaAuthUsuarioDAO {

    public static void main(String[] args) {
        try {
            AuthUsuarioDAO dao = new AuthUsuarioDAO();

            // 1. Registro: se crea un usuario temporal con la clave en hash
            AuthUsuario nuevo = new AuthUsuario();
            nuevo.setCorreo("temporal@correo.com");
            nuevo.setClave(ClaveUtil.hash("abcd"));
            dao.crear(nuevo);
            System.out.println("1. Registrado");

            // 2. Inicio de sesion con la clave correcta
            AuthUsuario credenciales = new AuthUsuario();
            credenciales.setCorreo("temporal@correo.com");
            credenciales.setClave(ClaveUtil.hash("abcd"));
            AuthUsuario ok = dao.iniciarSesion(credenciales);
            System.out.println("2. Login con clave correcta: id=" + (ok != null ? ok.getIdUsuario() : null));

            // 3. Inicio de sesion con una clave incorrecta
            credenciales.setClave(ClaveUtil.hash("xxxx"));
            System.out.println("3. Login con clave incorrecta: " + dao.iniciarSesion(credenciales));

            // 4. Eliminar el usuario temporal
            System.out.println("4. Eliminado: " + dao.eliminar(ok));

            // 5. Inicio de sesion tras eliminar: ya no debe existir
            credenciales.setClave(ClaveUtil.hash("abcd"));
            System.out.println("5. Login tras eliminar: " + dao.iniciarSesion(credenciales));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
