package com.crudweb.servlet;

import com.crudweb.dao.AuthUsuarioDAO;
import com.crudweb.model.AuthUsuario;
import com.crudweb.util.ClaveUtil;


import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;



@WebServlet ("/registro")
public class RegistroServlet extends HttpServlet {
    private final AuthUsuarioDAO usuarioDAO = new AuthUsuarioDAO();
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response )
    throws ServletException, IOException
    {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/registro.jsp");
        dispatcher.forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException{

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");
        String confirmar =request.getParameter("confirmar");

        String error = validaciones(correo, clave, confirmar);
        if (error != null) {
            mostrarError(request, response, correo, error);
            return;
        }

        AuthUsuario usuario = new  AuthUsuario();
        usuario.setCorreo(correo.trim());
        usuario.setClave(ClaveUtil.hash(clave));

        try {
            usuarioDAO.crear(usuario);
            
        } catch (SQLIntegrityConstraintViolationException e) {
            mostrarError(request, response, correo, "Ese correo ya esta registrado.");
            return;

        }
        catch (SQLException  e) {
            throw new ServletException("Error al registrar el usuario", e);

        }
        //por seguridad no se guarda el  hash
        usuario.setClave(null);
        request.getSession().setAttribute("usuario", usuario);
        response.sendRedirect(request.getContextPath()+"/cliente");
        
    }

    /* Devuelve el mensaje de error, o null si los datos son validos */
    private String validaciones(String correo, String clave, String confirmar) {

        if (correo == null || correo.trim().isEmpty() || clave == null || clave.isEmpty()) {
            return "El correo y la clave son obligatorios.";
        }
        if (!clave.equals(confirmar)) {
            return "Las claves no coinciden.";
        }
        return null;
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response,
            String correo, String mensaje) throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.setAttribute("correo", correo);
        request.getRequestDispatcher("/WEB-INF/jsp/registro.jsp").forward(request, response);
    }


    
    
}
