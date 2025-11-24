package com.construmade.accesos;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class AccesoServlet extends HttpServlet {

    private final AccesosDAO dao = new AccesosDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        if (accion == null) {
            // Por defecto mostrar formulario
            List<Acceso> lista = dao.listar();
            req.setAttribute("accesos", lista);
            req.getRequestDispatcher("accesos/formulario.jsp").forward(req, resp);

        } else if (accion.equals("listar")) {
            List<Acceso> lista = dao.listar();
            req.setAttribute("accesos", lista);
            req.getRequestDispatcher("accesos/listar.jsp").forward(req, resp);

        } else if (accion.equals("nuevo")) {
            List<Acceso> lista = dao.listar();
            req.setAttribute("accesos", lista);
            req.getRequestDispatcher("accesos/formulario.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        if (accion != null && accion.equals("guardar")) {
            String nombre = req.getParameter("nombre");
            String cc = req.getParameter("cc");
            String perfil = req.getParameter("perfil");

            int nuevoId = dao.listar().size() + 1;
            Acceso nuevo = new Acceso(nuevoId, cc, nombre, perfil);
            dao.agregar(nuevo);

            resp.sendRedirect(req.getContextPath() + "/accesos?accion=listar");
        }
    }
}





