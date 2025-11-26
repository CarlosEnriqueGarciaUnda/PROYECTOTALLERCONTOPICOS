package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Lenguas;

public class LenguasDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // ================================
    //      OBTENER TODOS
    // ================================
    public List<Lenguas> obtenerTodos() {
        List<Lenguas> lista = new ArrayList<>();
        String sql = "SELECT * FROM lenguas";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Lenguas l = new Lenguas();

                l.setEntidad(rs.getInt("ENTIDAD"));
                l.setMun(rs.getInt("MUN"));
                l.setLoc(rs.getInt("LOC"));

                l.setP3ym_hli(rs.getInt("P3YM_HLI"));
                l.setP3ym_hli_f(rs.getInt("P3YM_HLI_F"));
                l.setP3ym_hli_m(rs.getInt("P3YM_HLI_M"));

                l.setP3hlinhe(rs.getInt("P3HLINHE"));
                l.setP3hlinhe_f(rs.getInt("P3HLINHE_F"));
                l.setP3hlinhe_m(rs.getInt("P3HLINHE_M"));

                l.setP3hli_he(rs.getInt("P3HLI_HE"));
                l.setP3hli_he_f(rs.getInt("P3HLI_HE_F"));
                l.setP3hli_he_m(rs.getInt("P3HLI_HE_M"));

                l.setP5_hli(rs.getInt("P5_HLI"));
                l.setP5_hli_nhe(rs.getInt("P5_HLI_NHE"));
                l.setP5_hli_he(rs.getInt("P5_HLI_HE"));

                l.setPhog_ind(rs.getInt("PHOG_IND"));

                l.setPob_afro(rs.getInt("POB_AFRO"));
                l.setPob_afro_f(rs.getInt("POB_AFRO_F"));
                l.setPob_afro_m(rs.getInt("POB_AFRO_M"));

                lista.add(l);
            }

        } catch (SQLException ex) {
            System.out.println("Error obtenerTodos(): " + ex.getMessage());
        }

        return lista;
    }

    // ================================
    //      AGREGAR
    // ================================
    public boolean agregar(Lenguas l) {
        String sql = "INSERT INTO lenguas (ENTIDAD, MUN, LOC, "
                + "P3YM_HLI, P3YM_HLI_F, P3YM_HLI_M, "
                + "P3HLINHE, P3HLINHE_F, P3HLINHE_M, "
                + "P3HLI_HE, P3HLI_HE_F, P3HLI_HE_M, "
                + "P5_HLI, P5_HLI_NHE, P5_HLI_HE, "
                + "PHOG_IND, POB_AFRO, POB_AFRO_F, POB_AFRO_M) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, l.getEntidad());
            ps.setInt(2, l.getMun());
            ps.setInt(3, l.getLoc());

            ps.setInt(4, l.getP3ym_hli());
            ps.setInt(5, l.getP3ym_hli_f());
            ps.setInt(6, l.getP3ym_hli_m());

            ps.setInt(7, l.getP3hlinhe());
            ps.setInt(8, l.getP3hlinhe_f());
            ps.setInt(9, l.getP3hlinhe_m());

            ps.setInt(10, l.getP3hli_he());
            ps.setInt(11, l.getP3hli_he_f());
            ps.setInt(12, l.getP3hli_he_m());

            ps.setInt(13, l.getP5_hli());
            ps.setInt(14, l.getP5_hli_nhe());
            ps.setInt(15, l.getP5_hli_he());

            ps.setInt(16, l.getPhog_ind());

            ps.setInt(17, l.getPob_afro());
            ps.setInt(18, l.getPob_afro_f());
            ps.setInt(19, l.getPob_afro_m());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error agregar(): " + ex.getMessage());
            return false;
        }
    }

    // ================================
    //      ACTUALIZAR
    // ================================
    public boolean actualizar(Lenguas l) {
        String sql = "UPDATE lenguas SET "
                + "P3YM_HLI=?, P3YM_HLI_F=?, P3YM_HLI_M=?, "
                + "P3HLINHE=?, P3HLINHE_F=?, P3HLINHE_M=?, "
                + "P3HLI_HE=?, P3HLI_HE_F=?, P3HLI_HE_M=?, "
                + "P5_HLI=?, P5_HLI_NHE=?, P5_HLI_HE=?, "
                + "PHOG_IND=?, POB_AFRO=?, POB_AFRO_F=?, POB_AFRO_M=? "
                + "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, l.getP3ym_hli());
            ps.setInt(2, l.getP3ym_hli_f());
            ps.setInt(3, l.getP3ym_hli_m());

            ps.setInt(4, l.getP3hlinhe());
            ps.setInt(5, l.getP3hlinhe_f());
            ps.setInt(6, l.getP3hlinhe_m());

            ps.setInt(7, l.getP3hli_he());
            ps.setInt(8, l.getP3hli_he_f());
            ps.setInt(9, l.getP3hli_he_m());

            ps.setInt(10, l.getP5_hli());
            ps.setInt(11, l.getP5_hli_nhe());
            ps.setInt(12, l.getP5_hli_he());

            ps.setInt(13, l.getPhog_ind());

            ps.setInt(14, l.getPob_afro());
            ps.setInt(15, l.getPob_afro_f());
            ps.setInt(16, l.getPob_afro_m());

            ps.setInt(17, l.getEntidad());
            ps.setInt(18, l.getMun());
            ps.setInt(19, l.getLoc());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error actualizar(): " + ex.getMessage());
            return false;
        }
    }

    // ================================
    //      ELIMINAR
    // ================================
    public boolean eliminar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM lenguas WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error eliminar(): " + ex.getMessage());
            return false;
        }
    }
}
