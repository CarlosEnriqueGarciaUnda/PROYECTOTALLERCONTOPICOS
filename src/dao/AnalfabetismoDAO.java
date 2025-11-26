package dao;

import config.Conexion;
import model.Analfabetismo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnalfabetismoDAO {

    private Connection con;

    public AnalfabetismoDAO() {
        con = Conexion.getConnection();
    }

    // obtenerTodos() -> devuelve lista completa
    public List<Analfabetismo> obtenerTodos() {
        List<Analfabetismo> lista = new ArrayList<>();
        String sql = "SELECT * FROM analfabetismo";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Analfabetismo a = new Analfabetismo();

                a.setEntidad(rs.getInt("ENTIDAD"));
                a.setMun(rs.getInt("MUN"));
                a.setLoc(rs.getInt("LOC"));
                a.setP3a5_noa(rs.getInt("P3A5_NOA"));
                a.setP3a5_noa_f(rs.getInt("P3A5_NOA_F"));
                a.setP3a5_noa_m(rs.getInt("P3A5_NOA_M"));
                a.setP6a11_noa(rs.getInt("P6A11_NOA"));
                a.setP6a11_noaf(rs.getInt("P6A11_NOAF"));
                a.setP6a11_noam(rs.getInt("P6A11_NOAM"));
                a.setP12a14noa(rs.getInt("P12A14NOA"));
                a.setP12a14noaf(rs.getInt("P12A14NOAF"));
                a.setP12a14noam(rs.getInt("P12A14NOAM"));
                a.setP8a14an(rs.getInt("P8A14AN"));
                a.setP8a14an_f(rs.getInt("P8A14AN_F"));
                a.setP8a14an_m(rs.getInt("P8A14AN_M"));
                a.setP15ym_an(rs.getInt("P15YM_AN"));
                a.setP15ym_an_f(rs.getInt("P15YM_AN_F"));
                a.setP15ym_an_m(rs.getInt("P15YM_AN_M"));
                a.setP15ym_se(rs.getInt("P15YM_SE"));
                a.setP15ym_se_f(rs.getInt("P15YM_SE_F"));
                a.setP15ym_se_m(rs.getInt("P15YM_SE_M"));

                lista.add(a);
            }

        } catch (SQLException e) {
            System.out.println("ERROR obtenerTodos(): " + e.getMessage());
        }

        return lista;
    }

    // agregar -> inserta un registro
    public boolean agregar(Analfabetismo a) {
        String sql = "INSERT INTO analfabetismo (ENTIDAD, MUN, LOC, "
                + "P3A5_NOA, P3A5_NOA_F, P3A5_NOA_M, "
                + "P6A11_NOA, P6A11_NOAF, P6A11_NOAM, "
                + "P12A14NOA, P12A14NOAF, P12A14NOAM, "
                + "P8A14AN, P8A14AN_F, P8A14AN_M, "
                + "P15YM_AN, P15YM_AN_F, P15YM_AN_M, "
                + "P15YM_SE, P15YM_SE_F, P15YM_SE_M) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getEntidad());
            ps.setInt(2, a.getMun());
            ps.setInt(3, a.getLoc());
            ps.setInt(4, a.getP3a5_noa());
            ps.setInt(5, a.getP3a5_noa_f());
            ps.setInt(6, a.getP3a5_noa_m());
            ps.setInt(7, a.getP6a11_noa());
            ps.setInt(8, a.getP6a11_noaf());
            ps.setInt(9, a.getP6a11_noam());
            ps.setInt(10, a.getP12a14noa());
            ps.setInt(11, a.getP12a14noaf());
            ps.setInt(12, a.getP12a14noam());
            ps.setInt(13, a.getP8a14an());
            ps.setInt(14, a.getP8a14an_f());
            ps.setInt(15, a.getP8a14an_m());
            ps.setInt(16, a.getP15ym_an());
            ps.setInt(17, a.getP15ym_an_f());
            ps.setInt(18, a.getP15ym_an_m());
            ps.setInt(19, a.getP15ym_se());
            ps.setInt(20, a.getP15ym_se_f());
            ps.setInt(21, a.getP15ym_se_m());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("ERROR agregar(): " + e.getMessage());
            return false;
        }
    }

    // actualizar -> actualiza campos (claves primarias usadas para WHERE)
    public boolean actualizar(Analfabetismo a) {

        String sql =
            "UPDATE analfabetismo SET "
            + "P3A5_NOA=?, P3A5_NOA_F=?, P3A5_NOA_M=?, "
            + "P6A11_NOA=?, P6A11_NOAF=?, P6A11_NOAM=?, "
            + "P12A14NOA=?, P12A14NOAF=?, P12A14NOAM=?, "
            + "P8A14AN=?, P8A14AN_F=?, P8A14AN_M=?, "
            + "P15YM_AN=?, P15YM_AN_F=?, P15YM_AN_M=?, "
            + "P15YM_SE=?, P15YM_SE_F=?, P15YM_SE_M=? "
            + "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getP3a5_noa());
            ps.setInt(2, a.getP3a5_noa_f());
            ps.setInt(3, a.getP3a5_noa_m());
            ps.setInt(4, a.getP6a11_noa());
            ps.setInt(5, a.getP6a11_noaf());
            ps.setInt(6, a.getP6a11_noam());
            ps.setInt(7, a.getP12a14noa());
            ps.setInt(8, a.getP12a14noaf());
            ps.setInt(9, a.getP12a14noam());
            ps.setInt(10, a.getP8a14an());
            ps.setInt(11, a.getP8a14an_f());
            ps.setInt(12, a.getP8a14an_m());
            ps.setInt(13, a.getP15ym_an());
            ps.setInt(14, a.getP15ym_an_f());
            ps.setInt(15, a.getP15ym_an_m());
            ps.setInt(16, a.getP15ym_se());
            ps.setInt(17, a.getP15ym_se_f());
            ps.setInt(18, a.getP15ym_se_m());

            ps.setInt(19, a.getEntidad());
            ps.setInt(20, a.getMun());
            ps.setInt(21, a.getLoc());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR actualizar(): " + e.getMessage());
            return false;
        }
    }

    // eliminar
    public boolean eliminar(int entidad, int mun, int loc) {

        String sql = "DELETE FROM analfabetismo WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("ERROR eliminar(): " + e.getMessage());
            return false;
        }
    }
}
