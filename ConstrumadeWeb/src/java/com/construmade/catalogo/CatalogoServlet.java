package com.construmade.catalogo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class CatalogoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd = request.getRequestDispatcher("catalogo/catalogo.jsp");
        rd.forward(request, response);
    }
}


