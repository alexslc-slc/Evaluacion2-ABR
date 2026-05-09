package com.techglobal.dao.mysql;

import com.techglobal.connection.MySQLConnection;
import com.techglobal.dao.RubroDAO;
import com.techglobal.model.Rubro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RubroMySQLDAO implements RubroDAO {

    @Override
    public void insertar(Rubro r) throws Exception {
        String sql = "INSERT INTO rubros (id_rubro, descripcion, sector, nivel_riesgo) VALUES (?,?,?,?)";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getIdRubro());
            ps.setString(2, r.getDescripcion());
            ps.setString(3, r.getSector());
            ps.setString(4, r.getNivelRiesgo());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Rubro> listar() throws Exception {
        List<Rubro> lista = new ArrayList<>();
        String sql = "SELECT * FROM rubros";
        try (Connection con = MySQLConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(fromRs(rs));
        }
        return lista;
    }

    @Override
    public Rubro buscarPorId(String idRubro) throws Exception {
        String sql = "SELECT * FROM rubros WHERE id_rubro = ?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, idRubro);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return fromRs(rs);
            }
        }
        return null;
    }

    @Override
    public void actualizar(Rubro r) throws Exception {
        String sql = "UPDATE rubros SET descripcion=?, sector=?, nivel_riesgo=? WHERE id_rubro=?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getDescripcion());
            ps.setString(2, r.getSector());
            ps.setString(3, r.getNivelRiesgo());
            ps.setString(4, r.getIdRubro());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String idRubro) throws Exception {
        String sql = "DELETE FROM rubros WHERE id_rubro=?";
        try (Connection con = MySQLConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, idRubro);
            ps.executeUpdate();
        }
    }

    // ── helper ──────────────────────────────────────────

    private Rubro fromRs(ResultSet rs) throws SQLException {
        return new Rubro(
            rs.getString("id_rubro"),
            rs.getString("descripcion"),
            rs.getString("sector"),
            rs.getString("nivel_riesgo"),
            "MYSQL"
        );
    }
}
