package com.construmade.servicios;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAO {

    private Connection conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/construmade";
            String user = "root";
            String password = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.err.println("[ServicioDAO] Error de conexión: " + e.getMessage());
            return null;
        }
    }

    public boolean insertar(Servicio s) {
        String sql = "INSERT INTO servicios (nombre_cliente, documento, correo, telefono, tipo_solicitud, descripcion, fecha) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getNombreCliente());
            ps.setString(2, s.getDocumento());
            ps.setString(3, s.getCorreo());
            ps.setString(4, s.getTelefono());
            ps.setString(5, s.getTipoSolicitud());
            ps.setString(6, s.getDescripcion());
            ps.setString(7, s.getFecha());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ServicioDAO] Error INSERT: " + e.getMessage());
            return false;
        }
    }

    public List<Servicio> listar() {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT id, nombre_cliente, documento, correo, telefono, tipo_solicitud, descripcion, fecha FROM servicios ORDER BY fecha DESC, id DESC";
        try (Connection conn = conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Servicio s = new Servicio();
                s.setId(rs.getInt("id"));
                s.setNombreCliente(rs.getString("nombre_cliente"));
                s.setDocumento(rs.getString("documento"));
                s.setCorreo(rs.getString("correo"));
                s.setTelefono(rs.getString("telefono"));
                s.setTipoSolicitud(rs.getString("tipo_solicitud"));
                s.setDescripcion(rs.getString("descripcion"));
                s.setFecha(rs.getString("fecha"));
                lista.add(s);
            }
        } catch (SQLException e) {
            System.err.println("[ServicioDAO] Error SELECT: " + e.getMessage());
        }
        return lista;
    }
}


