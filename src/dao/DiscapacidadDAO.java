package dao;

import config.Conexion;
import model.Discapacidad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscapacidadDAO {

    private Connection conn;

    public DiscapacidadDAO() {
        conn = Conexion.getConnection();
    }

    /**
     * Obtener todos los registros de la tabla discapacidad
     */
    public List<Discapacidad> obtenerTodos() {
        List<Discapacidad> lista = new ArrayList<>();
        String sql = "SELECT * FROM discapacidad";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Discapacidad d = new Discapacidad();

                d.setEntidad(rs.getInt("ENTIDAD"));
                d.setMun(rs.getInt("MUN"));
                d.setLoc(rs.getInt("LOC"));

                d.setPconDisc(rs.getString("PCON_DISC"));
                d.setPcdiscMot(rs.getString("PCDISC_MOT"));
                d.setPcdiscVis(rs.getString("PCDISC_VIS"));
                d.setPcdiscLeng(rs.getString("PCDISC_LENG"));
                d.setPcdiscAud(rs.getString("PCDISC_AUD"));
                d.setPcdiscMot2(rs.getString("PCDISC_MOT2"));
                d.setPcdiscMen(rs.getString("PCDISC_MEN"));

                d.setPconLimi(rs.getString("PCON_LIMI"));
                d.setPclimCsb(rs.getString("PCLIM_CSB"));
                d.setPclimVis(rs.getString("PCLIM_VIS"));
                d.setPclimHaco(rs.getString("PCLIM_HACO"));
                d.setPclimOaud(rs.getString("PCLIM_OAUD"));
                d.setPclimMot2(rs.getString("PCLIM_MOT2"));
                d.setPclimReCo(rs.getString("PCLIM_RE_CO"));
                d.setPclimPmen(rs.getString("PCLIM_PMEN"));
                d.setPsindLim(rs.getString("PSIND_LIM"));

                lista.add(d);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error obteniendo discapacidad: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Insertar registro nuevo
     */
    public boolean agregar(Discapacidad d) {
        String sql = "INSERT INTO discapacidad ("
                + "ENTIDAD, MUN, LOC,"
                + "PCON_DISC, PCDISC_MOT, PCDISC_VIS, PCDISC_LENG, PCDISC_AUD, PCDISC_MOT2, PCDISC_MEN,"
                + "PCON_LIMI, PCLIM_CSB, PCLIM_VIS, PCLIM_HACO, PCLIM_OAUD, PCLIM_MOT2, "
                + "PCLIM_RE_CO, PCLIM_PMEN, PSIND_LIM"
                + ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, d.getEntidad());
            ps.setInt(2, d.getMun());
            ps.setInt(3, d.getLoc());

            ps.setString(4, d.getPconDisc());
            ps.setString(5, d.getPcdiscMot());
            ps.setString(6, d.getPcdiscVis());
            ps.setString(7, d.getPcdiscLeng());
            ps.setString(8, d.getPcdiscAud());
            ps.setString(9, d.getPcdiscMot2());
            ps.setString(10, d.getPcdiscMen());

            ps.setString(11, d.getPconLimi());
            ps.setString(12, d.getPclimCsb());
            ps.setString(13, d.getPclimVis());
            ps.setString(14, d.getPclimHaco());
            ps.setString(15, d.getPclimOaud());
            ps.setString(16, d.getPclimMot2());
            ps.setString(17, d.getPclimReCo());
            ps.setString(18, d.getPclimPmen());
            ps.setString(19, d.getPsindLim());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error agregando discapacidad: " + e.getMessage());
        }

        return false;
    }

    /**
     * Actualizar registro existente
     */
    public boolean actualizar(Discapacidad d) {
        String sql = "UPDATE discapacidad SET "
                + "PCON_DISC=?, PCDISC_MOT=?, PCDISC_VIS=?, PCDISC_LENG=?, PCDISC_AUD=?, "
                + "PCDISC_MOT2=?, PCDISC_MEN=?, PCON_LIMI=?, PCLIM_CSB=?, PCLIM_VIS=?, "
                + "PCLIM_HACO=?, PCLIM_OAUD=?, PCLIM_MOT2=?, PCLIM_RE_CO=?, PCLIM_PMEN=?, PSIND_LIM=? "
                + "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getPconDisc());
            ps.setString(2, d.getPcdiscMot());
            ps.setString(3, d.getPcdiscVis());
            ps.setString(4, d.getPcdiscLeng());
            ps.setString(5, d.getPcdiscAud());
            ps.setString(6, d.getPcdiscMot2());
            ps.setString(7, d.getPcdiscMen());

            ps.setString(8, d.getPconLimi());
            ps.setString(9, d.getPclimCsb());
            ps.setString(10, d.getPclimVis());
            ps.setString(11, d.getPclimHaco());
            ps.setString(12, d.getPclimOaud());
            ps.setString(13, d.getPclimMot2());
            ps.setString(14, d.getPclimReCo());
            ps.setString(15, d.getPclimPmen());
            ps.setString(16, d.getPsindLim());

            ps.setInt(17, d.getEntidad());
            ps.setInt(18, d.getMun());
            ps.setInt(19, d.getLoc());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error actualizando discapacidad: " + e.getMessage());
        }

        return false;
    }

    /**
     * Eliminar registro por clave compuesta
     */
    public boolean eliminar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM discapacidad WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error eliminando discapacidad: " + e.getMessage());
        }

        return false;
    }

}
