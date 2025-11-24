package com.construmade.inventario;

import java.sql.*;
import java.util.*;

public class InventarioDAO {

    private Connection conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/construmade";
            String user = "root";
            String password = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.err.println("[InventarioDAO] Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public boolean insertarProducto(Inventario p) {
        String sql = "INSERT INTO inventario (nombre, codigo, descripcion, cantidad, precio) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getCodigo());
            stmt.setString(3, p.getDescripcion());
            stmt.setInt(4, p.getCantidad());
            stmt.setDouble(5, p.getPrecio());

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error INSERT: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Inventario> consultarProductos() {
        List<Inventario> lista = new ArrayList<>();
        String sql = "SELECT * FROM inventario ORDER BY codigo ASC";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Inventario p = new Inventario();
                p.setNombre(rs.getString("nombre"));
                p.setCodigo(rs.getString("codigo"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setPrecio(rs.getDouble("precio"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("[InventarioDAO] Error SELECT: " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }
}

