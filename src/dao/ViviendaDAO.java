package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Vivienda;

public class ViviendaDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // LISTAR
    public List<Vivienda> listar() {
        List<Vivienda> lista = new ArrayList<>();
        String sql = "SELECT * FROM vivienda";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Vivienda v = new Vivienda(
                        rs.getInt("ENTIDAD"),
                        rs.getInt("MUN"),
                        rs.getInt("LOC"),
                        rs.getInt("VIVTOT"),
                        rs.getInt("TVIVHAB"),
                        rs.getString("TVIVPAR"),
                        rs.getString("VIVPAR_HAB"),
                        rs.getString("VIVPARH_CV"),
                        rs.getString("TVIVPARHAB"),
                        rs.getString("VIVPAR_DES"),
                        rs.getString("VIVPAR_UT"),
                        rs.getString("OCUPVIVPAR")
                );
                lista.add(v);
            }

        } catch (Exception e) {
            System.out.println("Error al listar vivienda: " + e.getMessage());
        }

        return lista;
    }

    // INSERTAR
    public boolean insertar(Vivienda v) {
        String sql = "INSERT INTO vivienda (ENTIDAD, MUN, LOC, VIVTOT, TVIVHAB, TVIVPAR, "
                + "VIVPAR_HAB, VIVPARH_CV, TVIVPARHAB, VIVPAR_DES, VIVPAR_UT, OCUPVIVPAR) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, v.getEntidad());
            ps.setInt(2, v.getMun());
            ps.setInt(3, v.getLoc());
            ps.setInt(4, v.getVivot());
            ps.setInt(5, v.getTvihab());
            ps.setString(6, v.getTvivpar());
            ps.setString(7, v.getVivpar_hab());
            ps.setString(8, v.getVivparh_cv());
            ps.setString(9, v.getTvivparhab());
            ps.setString(10, v.getVivpar_des());
            ps.setString(11, v.getVivpar_ut());
            ps.setString(12, v.getOcupvivpar());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al insertar vivienda: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Vivienda v) {
        String sql = "UPDATE vivienda SET VIVTOT=?, TVIVHAB=?, TVIVPAR=?, VIVPAR_HAB=?, "
                + "VIVPARH_CV=?, TVIVPARHAB=?, VIVPAR_DES=?, VIVPAR_UT=?, OCUPVIVPAR=? "
                + "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, v.getVivot());
            ps.setInt(2, v.getTvihab());
            ps.setString(3, v.getTvivpar());
            ps.setString(4, v.getVivpar_hab());
            ps.setString(5, v.getVivparh_cv());
            ps.setString(6, v.getTvivparhab());
            ps.setString(7, v.getVivpar_des());
            ps.setString(8, v.getVivpar_ut());
            ps.setString(9, v.getOcupvivpar());
            ps.setInt(10, v.getEntidad());
            ps.setInt(11, v.getMun());
            ps.setInt(12, v.getLoc());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar vivienda: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM vivienda WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar vivienda: " + e.getMessage());
            return false;
        }
    }
}
