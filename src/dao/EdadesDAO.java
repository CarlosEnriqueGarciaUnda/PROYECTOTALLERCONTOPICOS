package dao;

import model.Edades;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EdadesDAO {

    private Connection conn;

    public EdadesDAO() {
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost/tu_base",
                "root",
                ""
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ------------------------------------------------------------
    //   OBTENER TODOS
    // ------------------------------------------------------------
    public List<Edades> obtenerTodos() {
        List<Edades> lista = new ArrayList<>();
        String sql = "SELECT * FROM edades";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Edades e = new Edades();

                e.setEntidad(rs.getInt("ENTIDAD"));
                e.setMun(rs.getInt("MUN"));
                e.setLoc(rs.getInt("LOC"));

                e.setP_0a4(rs.getString("P_0A4"));
                e.setP_0a4_f(rs.getString("P_0A4_F"));
                e.setP_0a4_m(rs.getString("P_0A4_M"));

                e.setP_5a9(rs.getString("P_5A9"));
                e.setP_5a9_f(rs.getString("P_5A9_F"));
                e.setP_5a9_m(rs.getString("P_5A9_M"));

                e.setP_10a14(rs.getString("P_10A14"));
                e.setP_10a14_f(rs.getString("P_10A14_F"));
                e.setP_10a14_m(rs.getString("P_10A14_M"));

                e.setP_15a19(rs.getString("P_15A19"));
                e.setP_15a19_f(rs.getString("P_15A19_F"));
                e.setP_15a19_m(rs.getString("P_15A19_M"));

                e.setP_20a24(rs.getString("P_20A24"));
                e.setP_20a24_f(rs.getString("P_20A24_F"));
                e.setP_20a24_m(rs.getString("P_20A24_M"));

                e.setP_25a29(rs.getString("P_25A29"));
                e.setP_25a29_f(rs.getString("P_25A29_F"));
                e.setP_25a29_m(rs.getString("P_25A29_M"));

                e.setP_30a34(rs.getString("P_30A34"));
                e.setP_30a34_f(rs.getString("P_30A34_F"));
                e.setP_30a34_m(rs.getString("P_30A34_M"));

                e.setP_35a39(rs.getString("P_35A39"));
                e.setP_35a39_f(rs.getString("P_35A39_F"));
                e.setP_35a39_m(rs.getString("P_35A39_M"));

                e.setP_40a44(rs.getString("P_40A44"));
                e.setP_40a44_f(rs.getString("P_40A44_F"));
                e.setP_40a44_m(rs.getString("P_40A44_M"));

                e.setP_45a49(rs.getString("P_45A49"));
                e.setP_45a49_f(rs.getString("P_45A49_F"));
                e.setP_45a49_m(rs.getString("P_45A49_M"));

                e.setP_50a54(rs.getString("P_50A54"));
                e.setP_50a54_f(rs.getString("P_50A54_F"));
                e.setP_50a54_m(rs.getString("P_50A54_M"));

                e.setP_55a59(rs.getString("P_55A59"));
                e.setP_55a59_f(rs.getString("P_55A59_F"));
                e.setP_55a59_m(rs.getString("P_55A59_M"));

                e.setP_60a64(rs.getString("P_60A64"));
                e.setP_60a64_f(rs.getString("P_60A64_F"));
                e.setP_60a64_m(rs.getString("P_60A64_M"));

                e.setP_65a69(rs.getString("P_65A69"));
                e.setP_65a69_f(rs.getString("P_65A69_F"));
                e.setP_65a69_m(rs.getString("P_65A69_M"));

                e.setP_70a74(rs.getString("P_70A74"));
                e.setP_70a74_f(rs.getString("P_70A74_F"));
                e.setP_70a74_m(rs.getString("P_70A74_M"));

                e.setP_75a79(rs.getString("P_75A79"));
                e.setP_75a79_f(rs.getString("P_75A79_F"));
                e.setP_75a79_m(rs.getString("P_75A79_M"));

                e.setP_80a84(rs.getString("P_80A84"));
                e.setP_80a84_f(rs.getString("P_80A84_F"));
                e.setP_80a84_m(rs.getString("P_80A84_M"));

                e.setP_85ymas(rs.getString("P_85YMAS"));
                e.setP_85ymas_f(rs.getString("P_85YMAS_F"));
                e.setP_85ymas_m(rs.getString("P_85YMAS_M"));

                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ------------------------------------------------------------
    //  AGREGAR
    // ------------------------------------------------------------
    public boolean agregar(Edades e) {
        String sql = "INSERT INTO edades VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getEntidad());
            ps.setInt(2, e.getMun());
            ps.setInt(3, e.getLoc());

            ps.setString(4, e.getP_0a4());
            ps.setString(5, e.getP_0a4_f());
            ps.setString(6, e.getP_0a4_m());

            ps.setString(7, e.getP_5a9());
            ps.setString(8, e.getP_5a9_f());
            ps.setString(9, e.getP_5a9_m());

            ps.setString(10, e.getP_10a14());
            ps.setString(11, e.getP_10a14_f());
            ps.setString(12, e.getP_10a14_m());

            ps.setString(13, e.getP_15a19());
            ps.setString(14, e.getP_15a19_f());
            ps.setString(15, e.getP_15a19_m());

            ps.setString(16, e.getP_20a24());
            ps.setString(17, e.getP_20a24_f());
            ps.setString(18, e.getP_20a24_m());

            ps.setString(19, e.getP_25a29());
            ps.setString(20, e.getP_25a29_f());
            ps.setString(21, e.getP_25a29_m());

            ps.setString(22, e.getP_30a34());
            ps.setString(23, e.getP_30a34_f());
            ps.setString(24, e.getP_30a34_m());

            ps.setString(25, e.getP_35a39());
            ps.setString(26, e.getP_35a39_f());
            ps.setString(27, e.getP_35a39_m());

            ps.setString(28, e.getP_40a44());
            ps.setString(29, e.getP_40a44_f());
            ps.setString(30, e.getP_40a44_m());

            ps.setString(31, e.getP_45a49());
            ps.setString(32, e.getP_45a49_f());
            ps.setString(33, e.getP_45a49_m());

            ps.setString(34, e.getP_50a54());
            ps.setString(35, e.getP_50a54_f());
            ps.setString(36, e.getP_50a54_m());

            ps.setString(37, e.getP_55a59());
            ps.setString(38, e.getP_55a59_f());
            ps.setString(39, e.getP_55a59_m());

            ps.setString(40, e.getP_60a64());
            ps.setString(41, e.getP_60a64_f());
            ps.setString(42, e.getP_60a64_m());

            ps.setString(43, e.getP_65a69());
            ps.setString(44, e.getP_65a69_f());
            ps.setString(45, e.getP_65a69_m());

            ps.setString(46, e.getP_70a74());
            ps.setString(47, e.getP_70a74_f());
            ps.setString(48, e.getP_70a74_m());

            ps.setString(49, e.getP_75a79());
            ps.setString(50, e.getP_75a79_f());
            ps.setString(51, e.getP_75a79_m());

            ps.setString(52, e.getP_80a84());
            ps.setString(53, e.getP_80a84_f());
            ps.setString(54, e.getP_80a84_m());

            ps.setString(55, e.getP_85ymas());
            ps.setString(56, e.getP_85ymas_f());
            ps.setString(57, e.getP_85ymas_m());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // ------------------------------------------------------------
    //  ACTUALIZAR
public boolean actualizar(Edades e) {
    String sql = 
        "UPDATE edades SET "
        + "P_0A4=?, P_0A4_F=?, P_0A4_M=?, "
        + "P_5A9=?, P_5A9_F=?, P_5A9_M=?, "
        + "P_10A14=?, P_10A14_F=?, P_10A14_M=?, "
        + "P_15A19=?, P_15A19_F=?, P_15A19_M=?, "
        + "P_20A24=?, P_20A24_F=?, P_20A24_M=?, "
        + "P_25A29=?, P_25A29_F=?, P_25A29_M=?, "
        + "P_30A34=?, P_30A34_F=?, P_30A34_M=?, "
        + "P_35A39=?, P_35A39_F=?, P_35A39_M=?, "
        + "P_40A44=?, P_40A44_F=?, P_40A44_M=?, "
        + "P_45A49=?, P_45A49_F=?, P_45A49_M=?, "
        + "P_50A54=?, P_50A54_F=?, P_50A54_M=?, "
        + "P_55A59=?, P_55A59_F=?, P_55A59_M=?, "
        + "P_60A64=?, P_60A64_F=?, P_60A64_M=?, "
        + "P_65A69=?, P_65A69_F=?, P_65A69_M=?, "
        + "P_70A74=?, P_70A74_F=?, P_70A74_M=?, "
        + "P_75A79=?, P_75A79_F=?, P_75A79_M=?, "
        + "P_80A84=?, P_80A84_F=?, P_80A84_M=?, "
        + "P_85YMAS=?, P_85YMAS_F=?, P_85YMAS_M=? "
        + "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            int i = 1;

            ps.setString(i++, e.getP_0a4());
            ps.setString(i++, e.getP_0a4_f());
            ps.setString(i++, e.getP_0a4_m());

            ps.setString(i++, e.getP_5a9());
            ps.setString(i++, e.getP_5a9_f());
            ps.setString(i++, e.getP_5a9_m());

            ps.setString(i++, e.getP_10a14());
            ps.setString(i++, e.getP_10a14_f());
            ps.setString(i++, e.getP_10a14_m());

            ps.setString(i++, e.getP_15a19());
            ps.setString(i++, e.getP_15a19_f());
            ps.setString(i++, e.getP_15a19_m());

            ps.setString(i++, e.getP_20a24());
            ps.setString(i++, e.getP_20a24_f());
            ps.setString(i++, e.getP_20a24_m());

            ps.setString(i++, e.getP_25a29());
            ps.setString(i++, e.getP_25a29_f());
            ps.setString(i++, e.getP_25a29_m());

            ps.setString(i++, e.getP_30a34());
            ps.setString(i++, e.getP_30a34_f());
            ps.setString(i++, e.getP_30a34_m());

            ps.setString(i++, e.getP_35a39());
            ps.setString(i++, e.getP_35a39_f());
            ps.setString(i++, e.getP_35a39_m());

            ps.setString(i++, e.getP_40a44());
            ps.setString(i++, e.getP_40a44_f());
            ps.setString(i++, e.getP_40a44_m());

            ps.setString(i++, e.getP_45a49());
            ps.setString(i++, e.getP_45a49_f());
            ps.setString(i++, e.getP_45a49_m());

            ps.setString(i++, e.getP_50a54());
            ps.setString(i++, e.getP_50a54_f());
            ps.setString(i++, e.getP_50a54_m());

            ps.setString(i++, e.getP_55a59());
            ps.setString(i++, e.getP_55a59_f());
            ps.setString(i++, e.getP_55a59_m());

            ps.setString(i++, e.getP_60a64());
            ps.setString(i++, e.getP_60a64_f());
            ps.setString(i++, e.getP_60a64_m());

            ps.setString(i++, e.getP_65a69());
            ps.setString(i++, e.getP_65a69_f());
            ps.setString(i++, e.getP_65a69_m());

            ps.setString(i++, e.getP_70a74());
            ps.setString(i++, e.getP_70a74_f());
            ps.setString(i++, e.getP_70a74_m());

            ps.setString(i++, e.getP_75a79());
            ps.setString(i++, e.getP_75a79_f());
            ps.setString(i++, e.getP_75a79_m());

            ps.setString(i++, e.getP_80a84());
            ps.setString(i++, e.getP_80a84_f());
            ps.setString(i++, e.getP_80a84_m());

            ps.setString(i++, e.getP_85ymas());
            ps.setString(i++, e.getP_85ymas_f());
            ps.setString(i++, e.getP_85ymas_m());

            // WHERE
            ps.setInt(i++, e.getEntidad());
            ps.setInt(i++, e.getMun());
            ps.setInt(i++, e.getLoc());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // ------------------------------------------------------------
    //  ELIMINAR
    // ------------------------------------------------------------
    public boolean eliminar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM edades WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
