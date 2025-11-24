package com.construmade.inventario;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class InventarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Inventario p = new Inventario();
        p.setNombre(request.getParameter("nombre"));
        p.setCodigo(request.getParameter("codigo"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setCantidad(Integer.parseInt(request.getParameter("cantidad")));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));

        InventarioDAO dao = new InventarioDAO();
        boolean exito = dao.insertarProducto(p);

        if (exito) {
            request.setAttribute("mensaje", "Producto registrado correctamente.");
        } else {
            request.setAttribute("mensaje", "No se pudo registrar el producto.");
        }

        request.setAttribute("productos", dao.consultarProductos());
        RequestDispatcher rd = request.getRequestDispatcher("inventario/listar.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        InventarioDAO dao = new InventarioDAO();
        request.setAttribute("productos", dao.consultarProductos());

        RequestDispatcher rd = request.getRequestDispatcher("inventario/listar.jsp");
        rd.forward(request, response);
    }
}

