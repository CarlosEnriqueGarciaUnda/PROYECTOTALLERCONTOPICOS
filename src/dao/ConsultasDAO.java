package dao;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasDAO {

    public String getSQL(int num) {

        switch (num) {
            case 1:
                return "SELECT COUNT(*) AS total FROM habitantes WHERE edad BETWEEN 4 AND 19";
            case 2:
                return "SELECT COUNT(*) AS total FROM habitantes WHERE edad = 70";
            case 3:
                return "SELECT entidad, SUM(vivpar_hab) FROM viviendas GROUP BY entidad";
            case 4:
                return "SELECT entidad, SUM(vivpar_des) FROM viviendas GROUP BY entidad";
            case 5:
                return "SELECT entidad, SUM(vivpar_ut) FROM viviendas GROUP BY entidad";
            case 6:
                return "SELECT municipio, SUM(vivtot) FROM viviendas GROUP BY municipio";
            case 7:
                return "SELECT entidad, (SUM(vivpar_des)/SUM(vivtot))*100 AS porcentaje FROM viviendas GROUP BY entidad";
            case 8:
                return "SELECT entidad, edad, COUNT(*) FROM habitantes GROUP BY entidad, edad";
            case 9:
                return "SELECT entidad, sexo, COUNT(*) FROM habitantes GROUP BY entidad, sexo";
            case 10:
                return "SELECT entidad, AVG(edad) FROM habitantes GROUP BY entidad";
            case 11:
                return "SELECT municipio, COUNT(*) AS total FROM habitantes GROUP BY municipio ORDER BY total DESC LIMIT 10";
            case 12:
                return "SELECT localidad, poblacion FROM localidades WHERE poblacion < 500";
            case 13:
                return "SELECT entidad, COUNT(*) FROM habitantes WHERE edad >= 60 GROUP BY entidad";
            case 14:
                return "SELECT vivienda_id, ocupantes FROM viviendas WHERE ocupantes > 5";
            case 15:
                return "SELECT localidad, SUM(poblacion) FROM habitantes GROUP BY localidad";
            case 16:
                return "SELECT entidad, "
                        + "SUM(CASE WHEN edad BETWEEN 0 AND 14 THEN 1 END) AS g1, "
                        + "SUM(CASE WHEN edad BETWEEN 15 AND 29 THEN 1 END) AS g2, "
                        + "SUM(CASE WHEN edad BETWEEN 30 AND 59 THEN 1 END) AS g3, "
                        + "SUM(CASE WHEN edad >= 60 THEN 1 END) AS g4 "
                        + "FROM habitantes GROUP BY entidad";
            case 17:
                return "SELECT entidad, SUM(poblacion) FROM habitantes GROUP BY entidad HAVING SUM(poblacion)>1000000";
            case 18:
                return "SELECT entidad, SUM(vivpar_hab), SUM(vivpar_des) FROM viviendas GROUP BY entidad";
            default:
                return null;
        }
    }

    public String[] getColumnas(int num) {

        switch (num) {
            case 1:
            case 2:
                return new String[]{"Total"};
            case 3:
            case 4:
            case 5:
                return new String[]{"Entidad", "Total"};
            case 6:
                return new String[]{"Municipio", "Total viviendas"};
            case 7:
                return new String[]{"Entidad", "% deshabitadas"};
            case 8:
                return new String[]{"Entidad", "Edad", "Cantidad"};
            case 9:
                return new String[]{"Entidad", "Sexo", "Cantidad"};
            case 10:
                return new String[]{"Entidad", "Edad promedio"};
            case 11:
                return new String[]{"Municipio", "Total habitantes"};
            case 12:
                return new String[]{"Localidad", "Población"};
            case 13:
                return new String[]{"Entidad", "Adultos mayores"};
            case 14:
                return new String[]{"ID Vivienda", "Ocupantes"};
            case 15:
                return new String[]{"Localidad", "Población total"};
            case 16:
                return new String[]{"Entidad", "0–14", "15–29", "30–59", "60+"};
            case 17:
                return new String[]{"Entidad", "Población total"};
            case 18:
                return new String[]{"Entidad", "Habitadas", "Deshabitadas"};
            default:
                return new String[]{};
        }
    }

    public List<Object[]> ejecutarConsulta(int num) {

        List<Object[]> lista = new ArrayList<>();
        String sql = getSQL(num);

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int cols = rs.getMetaData().getColumnCount();

            while (rs.next()) {
                Object[] fila = new Object[cols];

                for (int i = 0; i < cols; i++) {
                    fila[i] = rs.getObject(i + 1);
                }

                lista.add(fila);
            }

        } catch (Exception e) {
            System.out.println("Error consulta: " + e.getMessage());
        }

        return lista;
    }
}
