package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Salud;

public class SaludDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // LISTAR
    public List<Salud> listar() {
        List<Salud> lista = new ArrayList<>();
        String sql = "SELECT * FROM salud";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Salud s = new Salud(
                    rs.getInt("entidad"),
                    rs.getInt("mun"),
                    rs.getInt("loc"),
                    rs.getString("psinder"),
                    rs.getString("pder_ss"),
                    rs.getString("pder_imss"),
                    rs.getString("pder_iste"),
                    rs.getString("pder_istee"),
                    rs.getString("pafil_pdom"),
                    rs.getString("pder_segp"),
                    rs.getString("pder_imssb"),
                    rs.getString("pafil_ipriv"),
                    rs.getString("pafil_otrai")
                );
                lista.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error al listar salud: " + e.getMessage());
        }

        return lista;
    }

    // AGREGAR
    public boolean agregar(Salud s) {
        String sql = "INSERT INTO salud VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, s.getEntidad());
            ps.setInt(2, s.getMun());
            ps.setInt(3, s.getLoc());
            ps.setString(4, s.getPsinder());
            ps.setString(5, s.getPderSS());
            ps.setString(6, s.getPderIMSS());
            ps.setString(7, s.getPderISTE());
            ps.setString(8, s.getPderISTEE());
            ps.setString(9, s.getAfilPDOM());
            ps.setString(10, s.getPderSEGP());
            ps.setString(11, s.getPderIMSSB());
            ps.setString(12, s.getAfilIPRIV());
            ps.setString(13, s.getAfilOTRAI());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al agregar salud: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Salud s) {
        String sql = "UPDATE salud SET "
                + "psinder=?, pder_ss=?, pder_imss=?, pder_iste=?, pder_istee=?, "
                + "pafil_pdom=?, pder_segp=?, pder_imssb=?, pafil_ipriv=?, pafil_otrai=? "
                + "WHERE entidad=? AND mun=? AND loc=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, s.getPsinder());
            ps.setString(2, s.getPderSS());
            ps.setString(3, s.getPderIMSS());
            ps.setString(4, s.getPderISTE());
            ps.setString(5, s.getPderISTEE());
            ps.setString(6, s.getAfilPDOM());
            ps.setString(7, s.getPderSEGP());
            ps.setString(8, s.getPderIMSSB());
            ps.setString(9, s.getAfilIPRIV());
            ps.setString(10, s.getAfilOTRAI());

            ps.setInt(11, s.getEntidad());
            ps.setInt(12, s.getMun());
            ps.setInt(13, s.getLoc());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar salud: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM salud WHERE entidad=? AND mun=? AND loc=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar salud: " + e.getMessage());
            return false;
        }
    }
}
