package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Localidades;

public class LocalidadesDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // ======================================================
    //                  OBTENER TODOS
    // ======================================================
    public List<Localidades> obtenerTodos() {
        List<Localidades> lista = new ArrayList<>();
        String sql = "SELECT * FROM localidades";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Localidades l = new Localidades();

                l.setIdentidad(rs.getInt("IDENTIDAD"));
                l.setIdMunicipio(rs.getInt("IDMUNICIPIO"));
                l.setIdLocalidad(rs.getInt("IDLOCALIDAD"));
                l.setNomLoc(rs.getString("NOM_LOC"));
                l.setLongitud(rs.getString("LONGITUD"));
                l.setLatitud(rs.getString("LATITUD"));
                l.setAltitud(rs.getString("ALTITUD"));
                l.setPobTot(rs.getInt("POBTOT"));
                l.setPobFem(rs.getInt("POBFEM"));
                l.setPobMas(rs.getInt("POBMAS"));

                lista.add(l);
            }

        } catch (SQLException ex) {
            System.out.println("Error obtenerTodos(): " + ex.getMessage());
        }

        return lista;
    }

    // ======================================================
    //                      AGREGAR
    // ======================================================
    public boolean agregar(Localidades l) {
        String sql = "INSERT INTO localidades (IDENTIDAD, IDMUNICIPIO, IDLOCALIDAD, "
                + "NOM_LOC, LONGITUD, LATITUD, ALTITUD, POBTOT, POBFEM, POBMAS) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, l.getIdentidad());
            ps.setInt(2, l.getIdMunicipio());
            ps.setInt(3, l.getIdLocalidad());
            ps.setString(4, l.getNomLoc());
            ps.setString(5, l.getLongitud());
            ps.setString(6, l.getLatitud());
            ps.setString(7, l.getAltitud());
            ps.setInt(8, l.getPobTot());
            ps.setInt(9, l.getPobFem());
            ps.setInt(10, l.getPobMas());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error agregar(): " + ex.getMessage());
            return false;
        }
    }

    // ======================================================
    //                      ACTUALIZAR
    // ======================================================
    public boolean actualizar(Localidades l) {
        String sql = "UPDATE localidades SET "
                + "NOM_LOC=?, LONGITUD=?, LATITUD=?, ALTITUD=?, "
                + "POBTOT=?, POBFEM=?, POBMAS=? "
                + "WHERE IDENTIDAD=? AND IDMUNICIPIO=? AND IDLOCALIDAD=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, l.getNomLoc());
            ps.setString(2, l.getLongitud());
            ps.setString(3, l.getLatitud());
            ps.setString(4, l.getAltitud());
            ps.setInt(5, l.getPobTot());
            ps.setInt(6, l.getPobFem());
            ps.setInt(7, l.getPobMas());

            ps.setInt(8, l.getIdentidad());
            ps.setInt(9, l.getIdMunicipio());
            ps.setInt(10, l.getIdLocalidad());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error actualizar(): " + ex.getMessage());
            return false;
        }
    }

    // ======================================================
    //                      ELIMINAR
    // ======================================================
    public boolean eliminar(int identidad, int idMunicipio, int idLocalidad) {
        String sql = "DELETE FROM localidades WHERE IDENTIDAD=? AND IDMUNICIPIO=? AND IDLOCALIDAD=?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, identidad);
            ps.setInt(2, idMunicipio);
            ps.setInt(3, idLocalidad);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error eliminar(): " + ex.getMessage());
            return false;
        }
    }
}
