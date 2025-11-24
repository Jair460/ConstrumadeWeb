package com.construmade.servicios;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

public class ServiciosServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Servicio s = new Servicio();
        s.setNombreCliente(request.getParameter("nombre_cliente"));
        s.setDocumento(request.getParameter("documento"));
        s.setCorreo(request.getParameter("correo"));
        s.setTelefono(request.getParameter("telefono"));
        s.setTipoSolicitud(request.getParameter("tipo_solicitud"));
        s.setDescripcion(request.getParameter("descripcion"));
        s.setFecha(LocalDate.now().toString());

        ServicioDAO dao = new ServicioDAO();
        boolean ok = dao.insertar(s);

        request.setAttribute("mensaje", ok ? "Solicitud registrada correctamente." : "No se pudo registrar la solicitud.");
        request.setAttribute("servicios", dao.listar());

        RequestDispatcher rd = request.getRequestDispatcher("servicios/listar.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServicioDAO dao = new ServicioDAO();
        request.setAttribute("servicios", dao.listar());

        RequestDispatcher rd = request.getRequestDispatcher("servicios/listar.jsp");
        rd.forward(request, response);
    }
}



