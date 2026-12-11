package com.crudweb.servlet;

import com.crudweb.dao.AuthUsuarioDAO;
import com.crudweb.dao.ClienteDAO;
import com.crudweb.dao.SolicitudDAO;
import com.crudweb.model.AuthUsuario;
import com.crudweb.model.Cliente;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final SolicitudDAO solicitudDAO = new SolicitudDAO();
    private final AuthUsuarioDAO usuarioDAO = new AuthUsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);

        // mensaje de una sola vez: se pasa a la peticion y se borra de la sesion
        Object mensaje = sesion.getAttribute("mensaje");
        if (mensaje != null) {
            request.setAttribute("mensaje", mensaje);
            sesion.removeAttribute("mensaje");
        }

        request.getRequestDispatcher("/WEB-INF/jsp/cliente.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String valor = request.getParameter("accion");

        if ("eliminar".equals(valor)) {
            eliminarCuenta(request, response);
        } else {
            guardar(request, response);
        }
    }

    private void eliminarCuenta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        AuthUsuario usuario = (AuthUsuario) sesion.getAttribute("usuario");
        Cliente cliente = (Cliente) sesion.getAttribute("cliente");

        try {
            // orden controlado desde Java (no hay llaves foraneas): solicitudes -> cliente -> usuario
            if (cliente != null) {
                solicitudDAO.eliminarPorCliente(cliente);
                clienteDAO.eliminar(cliente);
            }
            usuarioDAO.eliminar(usuario);
        } catch (SQLException e) {
            throw new ServletException("Error al eliminar la cuenta", e);
        }

        sesion.invalidate();
        response.sendRedirect(request.getContextPath() + "/");
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        AuthUsuario usuario = (AuthUsuario) sesion.getAttribute("usuario");
        Cliente actual = (Cliente) sesion.getAttribute("cliente");

        Cliente cliente = new Cliente();
        cliente.setIdUsuario(usuario.getIdUsuario());
        cliente.setTipoDocumentoIdentidad(request.getParameter("tipoDocumento"));
        cliente.setNumeroDocumentoIdentidad(limpiar(request.getParameter("numeroDocumento")));
        cliente.setNombres(limpiar(request.getParameter("nombres")));
        cliente.setApellidos(limpiar(request.getParameter("apellidos")));
        cliente.setTelefono(vacioANulo(request.getParameter("telefono")));
        cliente.setCorreoContacto(vacioANulo(request.getParameter("correoContacto")));

        String error = validaciones(cliente);
        if (error != null) {
            mostrarError(request, response, cliente, error);
            return;
        }

        try {
            if (actual == null) {
                clienteDAO.crear(cliente);
            } else {
                cliente.setIdCliente(actual.getIdCliente());

                if (!clienteDAO.actualizar(cliente)) {
                    mostrarError(request, response, cliente, "No se encontro el cliente.");
                    return;
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            mostrarError(request, response, cliente, "Ese numero de documento ya esta registrado.");
            return;
        } catch (SQLException e) {
            throw new ServletException("Error al guardar el cliente", e);
        }

        sesion.setAttribute("cliente", cliente);
        sesion.setAttribute("mensaje", actual == null ? "Datos guardados." : "Datos actualizados.");
        response.sendRedirect(request.getContextPath() + "/cliente");
    }

    private String validaciones(Cliente c) {
        String tipo = c.getTipoDocumentoIdentidad();
        if (tipo == null || !(tipo.equals("CC") || tipo.equals("CE") || tipo.equals("PA"))) {
            return "Seleccione un tipo de documento valido.";
        }
        if (c.getNumeroDocumentoIdentidad().isEmpty() || c.getNombres().isEmpty()
                || c.getApellidos().isEmpty()) {
            return "Documento, nombres y apellidos son obligatorios.";
        }
        return null;
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response,
            Cliente cliente, String mensaje) throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.setAttribute("cliente", cliente); // los datos escritos se conservan
        request.getRequestDispatcher("/WEB-INF/jsp/cliente.jsp").forward(request, response);
    }

    // campos opcionales: vacio -> null (la columna acepta NULL)
    private String vacioANulo(String valor) {
        String limpio = limpiar(valor);
        return limpio.isEmpty() ? null : limpio;
    }

    // devuelve el texto sin espacios al inicio/final; null se vuelve ""
    private String limpiar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
