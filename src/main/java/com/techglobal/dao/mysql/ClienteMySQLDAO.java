package com.techglobal.dao.mysql;

import com.techglobal.connection.MySQLConnection;
import com.techglobal.dao.ClienteDAO;
import com.techglobal.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteMySQLDAO implements ClienteDAO {

    @Override
    public void insertar(Cliente c) throws Exception {
        String sql = "INSERT INTO clientes (ruc, razon_social, fecha_registro, id_rubro) VALUES (?,?,?,?)";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getRuc());
            ps.setString(2, c.getRazonSocial());
            ps.setString(3, c.getFechaRegistro());
            ps.setString(4, c.getIdRubro());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Cliente> listar() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try (Connection con = MySQLConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(fromRs(rs));
        }
        return lista;
    }

    @Override
    public Cliente buscarPorRuc(String ruc) throws Exception {
        String sql = "SELECT * FROM clientes WHERE ruc = ?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ruc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return fromRs(rs);
            }
        }
        return null;
    }

    @Override
    public void actualizar(Cliente c) throws Exception {
        String sql = "UPDATE clientes SET razon_social=?, fecha_registro=?, id_rubro=? WHERE ruc=?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getRazonSocial());
            ps.setString(2, c.getFechaRegistro());
            ps.setString(3, c.getIdRubro());
            ps.setString(4, c.getRuc());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String ruc) throws Exception {
        String sql = "DELETE FROM clientes WHERE ruc=?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ruc);
            ps.executeUpdate();
        }
    }

    // ── helper ──────────────────────────────────────────

    private Cliente fromRs(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getString("ruc"),
            rs.getString("razon_social"),
            rs.getString("fecha_registro"),
            rs.getString("id_rubro"),
            "MYSQL"
        );
    }
}
