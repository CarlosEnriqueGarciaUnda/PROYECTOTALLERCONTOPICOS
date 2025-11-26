package dao;

import config.Conexion;
import model.Diccionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DiccionarioDAO {

    private Connection conn;

    public DiccionarioDAO() {
        conn = Conexion.getConnection();
    }

    /**
     * Obtiene todos los registros de la tabla diccionario.
     */
    public List<Diccionario> obtenerTodos() {
        List<Diccionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM diccionario ORDER BY mnem";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Diccionario d = new Diccionario(
                    rs.getString("mnem"),
                    rs.getString("indicador"),
                    rs.getString("descripcion"),
                    rs.getString("rangos"),
                    rs.getInt("longitud")
                );
                lista.add(d);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener datos: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Agrega un nuevo registro.
     */
    public boolean agregar(Diccionario d) {
        String sql = "INSERT INTO diccionario (mnem, indicador, descripcion, rangos, longitud) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getMnem());
            ps.setString(2, d.getIndicador());
            ps.setString(3, d.getDescripcion());
            ps.setString(4, d.getRangos());
            ps.setInt(5, d.getLongitud());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar registro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza un registro existente.
     */
    public boolean actualizar(Diccionario d) {
        String sql = "UPDATE diccionario SET indicador=?, descripcion=?, rangos=?, longitud=? WHERE mnem=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getIndicador());
            ps.setString(2, d.getDescripcion());
            ps.setString(3, d.getRangos());
            ps.setInt(4, d.getLongitud());
            ps.setString(5, d.getMnem());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar registro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un registro por su clave (mnem).
     */
    public boolean eliminar(String mnem) {
        String sql = "DELETE FROM diccionario WHERE mnem=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mnem);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar registro: " + e.getMessage());
            return false;
        }
    }
}
