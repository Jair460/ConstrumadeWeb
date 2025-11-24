package com.construmade.auth;

import java.sql.*;

public class UsuarioDAO {

    private Connection conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/construmade";
            String user = "root";
            String password = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.err.println("[UsuarioDAO] Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public Usuario encontrarPorUsername(String username) {
        String sql = "SELECT id, username, nombre_completo, email, rol, password_hash FROM usuarios WHERE username = ?";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setNombreCompleto(rs.getString("nombre_completo"));
                    u.setEmail(rs.getString("email"));
                    u.setRol(rs.getString("rol"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    return u;
                }
            }
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] Error SELECT: " + e.getMessage());
        }
        return null;
    }
}

