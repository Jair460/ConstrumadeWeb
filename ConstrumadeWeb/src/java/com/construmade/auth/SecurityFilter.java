package com.construmade.auth;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Set;

public class SecurityFilter implements Filter {

    private static final Set<String> PUBLIC_PATHS = Set.of(
        "/autenticacion",
        "/autenticacion/login.jsp"
    );

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI().substring(req.getContextPath().length());
        boolean publico = PUBLIC_PATHS.stream().anyMatch(path::startsWith);

        if (publico) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        Object usuario = (session != null) ? session.getAttribute("usuario") : null;

        if (usuario == null) {
            resp.sendRedirect(req.getContextPath() + "/autenticacion");
            return;
        }

        chain.doFilter(request, response);
    }
}

