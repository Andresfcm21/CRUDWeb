package com.crudweb.servlet;

import com.crudweb.dao.SolicitudDAO;
import com.crudweb.model.Cliente;
import com.crudweb.model.Solicitud;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/solicitudes")
public class SolicitudServlet extends HttpServlet {

    private final SolicitudDAO solicitudDAO = new SolicitudDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        Cliente cliente = (Cliente) sesion.getAttribute("cliente");

        if (cliente == null) {
            response.sendRedirect(request.getContextPath() + "/cliente");
            return;
        }

        // mensaje de una sola vez
        Object mensaje = sesion.getAttribute("mensaje");
        if (mensaje != null) {
            request.setAttribute("mensaje", mensaje);
            sesion.removeAttribute("mensaje");
        }

        try {
            List<Solicitud> solicitudes = solicitudDAO.consultarSolicitud(cliente);
            request.setAttribute("solicitudes", solicitudes);
        } catch (SQLException e) {
            throw new ServletException("Error al consultar las solicitudes", e);
        }

        request.getRequestDispatcher("/WEB-INF/jsp/solicitudes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);
        Cliente cliente = (Cliente) sesion.getAttribute("cliente");

        if (cliente == null) {
            response.sendRedirect(request.getContextPath() + "/cliente");
            return;
        }

        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            eliminar(request, response, sesion, cliente);
        } else {
            crear(request, response, sesion, cliente);
        }
    }

    private void crear(HttpServletRequest request, HttpServletResponse response,
            HttpSession sesion, Cliente cliente) throws ServletException, IOException {
        Solicitud solicitud = new Solicitud();
        solicitud.setIdCliente(cliente.getIdCliente());
        solicitud.setNumeroRadicado("RAD-" + System.currentTimeMillis());

        try {
            solicitudDAO.crear(solicitud);
            sesion.setAttribute("mensaje", "Solicitud creada.");
        } catch (SQLIntegrityConstraintViolationException e) {
            sesion.setAttribute("mensaje", "No se pudo generar un radicado unico, intente de nuevo.");
        } catch (SQLException e) {
            throw new ServletException("Error al crear la solicitud", e);
        }

        response.sendRedirect(request.getContextPath() + "/solicitudes");
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response,
            HttpSession sesion, Cliente cliente) throws ServletException, IOException {
        long idSolicitud;
        try {
            idSolicitud = Long.parseLong(request.getParameter("idSolicitud"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        Solicitud solicitud = new Solicitud();
        solicitud.setIdSolicitud(idSolicitud);
        solicitud.setIdCliente(cliente.getIdCliente()); // el dueño sale de la sesion

        try {
            boolean borrada = solicitudDAO.eliminar(solicitud);
            sesion.setAttribute("mensaje", borrada ? "Solicitud eliminada." : "No se encontro la solicitud.");
        } catch (SQLException e) {
            throw new ServletException("Error al eliminar la solicitud", e);
        }

        response.sendRedirect(request.getContextPath() + "/solicitudes");
    }
}