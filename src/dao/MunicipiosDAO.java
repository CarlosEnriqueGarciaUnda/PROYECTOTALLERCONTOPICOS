package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Municipios;

public class MunicipiosDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // LISTAR TODOS LOS MUNICIPIOS
    public List<Municipios> listar() {
        List<Municipios> lista = new ArrayList<>();
        String sql = "SELECT identidad, idmunicipio, nom_municipio FROM municipios";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Municipios m = new Municipios();
                m.setIdentidad(rs.getInt("identidad"));
                m.setIdMunicipio(rs.getInt("idmunicipio"));
                m.setNomMunicipio(rs.getString("nom_municipio"));
                lista.add(m);
            }

        } catch (Exception e) {
            System.out.println("Error al listar municipios: " + e.getMessage());
        }

        return lista;
    }

    // INSERTAR
    public boolean agregar(Municipios m) {
        String sql = "INSERT INTO municipios (identidad, idmunicipio, nom_municipio) VALUES (?, ?, ?)";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, m.getIdentidad());
            ps.setInt(2, m.getIdMunicipio());
            ps.setString(3, m.getNomMunicipio());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al agregar municipio: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Municipios m) {
        String sql = "UPDATE municipios SET idmunicipio = ?, nom_municipio = ? WHERE identidad = ?";

        try {
            con = Conexion.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, m.getIdMunicipio());
            ps.setString(2, m.getNomMunicipio());
            ps.setInt(3, m.getIdentidad());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar municipio: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int identidad, int idmunicipio) {
    String sql = "DELETE FROM municipios WHERE identidad = ? AND idmunicipio = ?";

    try {
        con = Conexion.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, identidad);
        ps.setInt(2, idmunicipio);
        ps.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error al eliminar municipio: " + e.getMessage());
        return false;
    }

    }
}