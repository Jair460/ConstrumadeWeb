package com.construmade.clientes;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ClientesServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Crear objeto Cliente con los datos del formulario
        Cliente c = new Cliente();
        c.setNombre(request.getParameter("nombre"));
        c.setDocumento(request.getParameter("documento"));
        c.setCorreo(request.getParameter("correo"));
        c.setTelefono(request.getParameter("telefono"));
        c.setDireccion(request.getParameter("direccion"));
        c.setCiudad(request.getParameter("ciudad"));

        // Insertar cliente en la BD
        ClienteDAO dao = new ClienteDAO();
        boolean exito = dao.insertarCliente(c);

        // Mensaje de confirmación
        if (exito) {
            request.setAttribute("mensaje", "Cliente registrado correctamente.");
        } else {
            request.setAttribute("mensaje", "No se pudo registrar el cliente.");
        }

        // Consultar lista de clientes y enviarla a la vista
        request.setAttribute("clientes", dao.consultarClientes());

        // Redirigir a listar.jsp dentro de la carpeta clientes
        RequestDispatcher rd = request.getRequestDispatcher("clientes/listar.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Consultar lista de clientes
        ClienteDAO dao = new ClienteDAO();
        request.setAttribute("clientes", dao.consultarClientes());

        // Redirigir a listar.jsp dentro de la carpeta clientes
        RequestDispatcher rd = request.getRequestDispatcher("clientes/listar.jsp");
        rd.forward(request, response);
    }
}














