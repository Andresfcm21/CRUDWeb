package com.crudweb.servlet;

import com.crudweb.dao.AuthUsuarioDAO;
import com.crudweb.dao.ClienteDAO;
import com.crudweb.model.AuthUsuario;
import com.crudweb.model.Cliente;
import com.crudweb.util.ClaveUtil;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.RequestDispatcher;


@WebServlet ("/login")
public class LoginServlet extends HttpServlet{

    private final AuthUsuarioDAO usuarioDAO = new AuthUsuarioDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");
        dispatcher.forward(request, response);
    }

    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setCharacterEncoding("UTF-8");
        
        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        if (correo == null || correo.trim().isEmpty() || clave == null || clave.isEmpty()){
            mostrarError(request, response, correo, "El correo y la clave son obligatorios");
            return;
        }

        AuthUsuario credenciales = new AuthUsuario();
        credenciales.setCorreo(correo.trim());
        credenciales.setClave(ClaveUtil.hash(clave));

        try {
            
            AuthUsuario usuario = usuarioDAO.iniciarSesion(credenciales);

            if (usuario == null) {
                mostrarError(request, response, correo, "Correo o clave incorrectos");
                return;
                
            }

            // se inicia nueva sesion, descartando la anterior si existe

            HttpSession anterior = request.getSession(false);
            if (anterior != null) {
                anterior.invalidate();
                
            }

            HttpSession sesion = request.getSession(true);
            sesion.setAttribute("usuario", usuario);

            Cliente cliente = clienteDAO.buscarPorUsuario(usuario.getIdUsuario());


            if (cliente == null) {
                response.sendRedirect(request.getContextPath() + "/cliente");
                
            } else {
                sesion.setAttribute("cliente", cliente);
                response.sendRedirect(request.getContextPath() + "/solicitudes");
            }
        } catch (SQLException e) {
            throw new ServletException("Error al iniciar sesion", e);

        }
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response,
            String correo, String mensaje) throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.setAttribute("correo", correo);
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }


    
}
