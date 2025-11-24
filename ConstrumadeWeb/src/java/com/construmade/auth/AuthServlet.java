package com.construmade.auth;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

public class AuthServlet extends HttpServlet {

    // Método para encriptar la contraseña con SHA-256
    private String hash(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            return raw; // fallback si falla el hash
        }
    }

    // GET: mostrar login.jsp o cerrar sesión
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("logout".equalsIgnoreCase(action)) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            req.setAttribute("mensaje", "Sesión cerrada correctamente.");
        }

        RequestDispatcher rd = req.getRequestDispatcher("autenticacion/login.jsp");
        rd.forward(req, resp);
    }

    // POST: procesar login
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = dao.encontrarPorUsername(username);

        if (u == null) {
            req.setAttribute("error", "Usuario no encontrado.");
            RequestDispatcher rd = req.getRequestDispatcher("autenticacion/login.jsp");
            rd.forward(req, resp);
            return;
        }

        String inputHash = hash(password);
        if (!inputHash.equals(u.getPasswordHash())) {
            req.setAttribute("error", "Credenciales inválidas.");
            RequestDispatcher rd = req.getRequestDispatcher("autenticacion/login.jsp");
            rd.forward(req, resp);
            return;
        }

        // Crear sesión
        HttpSession session = req.getSession(true);
        session.setAttribute("usuario", u);
        session.setAttribute("rol", u.getRol());

        // Redirigir al módulo principal
        resp.sendRedirect(req.getContextPath() + "/catalogo");
    }
}


