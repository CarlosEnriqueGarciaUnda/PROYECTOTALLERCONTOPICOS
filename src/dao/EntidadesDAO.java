package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Entidades;

public class EntidadesDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List<Entidades> obtenerTodos() {
        List<Entidades> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Entidades e = new Entidades();
                e.setIdentidad(rs.getInt("IDENTIDAD"));
                e.setNomEntidad(rs.getString("NOM_ENTIDAD"));
                e.setPobTot(rs.getInt("POBTOT"));
                e.setPobFem(rs.getInt("POBFEM"));
                e.setPobMas(rs.getInt("POBMAS"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            System.out.println("Error obtenerTodos(): " + ex.getMessage());
        }

        return lista;
    }

    public boolean agregar(Entidades e) {
        String sql = "INSERT INTO entidades (IDENTIDAD, NOM_ENTIDAD, POBTOT, POBFEM, POBMAS) VALUES (?,?,?,?,?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, e.getIdentidad());
            ps.setString(2, e.getNomEntidad());
            ps.setInt(3, e.getPobTot());
            ps.setInt(4, e.getPobFem());
            ps.setInt(5, e.getPobMas());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error agregar(): " + ex.getMessage());
            return false;
        }
    }

    public boolean actualizar(Entidades e) {
        String sql = "UPDATE entidades SET NOM_ENTIDAD=?, POBTOT=?, POBFEM=?, POBMAS=? WHERE IDENTIDAD=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, e.getNomEntidad());
            ps.setInt(2, e.getPobTot());
            ps.setInt(3, e.getPobFem());
            ps.setInt(4, e.getPobMas());
            ps.setInt(5, e.getIdentidad());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error actualizar(): " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int identidad) {
        String sql = "DELETE FROM entidades WHERE IDENTIDAD=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, identidad);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error eliminar(): " + ex.getMessage());
            return false;
        }
    }
}
