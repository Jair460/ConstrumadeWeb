package com.construmade.clientes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private Connection conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/construmade";
            String user = "root";
            String password = ""; // Ajusta según tu configuración
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.err.println("[ClienteDAO] Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public boolean insertarCliente(Cliente c) {
        String sql = "INSERT INTO clientes (nombre, documento, correo, telefono, direccion, ciudad) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNombre());
            stmt.setString(2, c.getDocumento());
            stmt.setString(3, c.getCorreo());
            stmt.setString(4, c.getTelefono());
            stmt.setString(5, c.getDireccion());
            stmt.setString(6, c.getCiudad());

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error INSERT: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Cliente> consultarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY id DESC";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setNombre(rs.getString("nombre"));
                c.setDocumento(rs.getString("documento"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setDireccion(rs.getString("direccion"));
                c.setCiudad(rs.getString("ciudad"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Error SELECT: " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }
}










