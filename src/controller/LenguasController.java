package controller;

import dao.LenguasDAO;
import java.util.List;
import model.Lenguas;
import view.LenguasView;

public class LenguasController {

    private LenguasView vista;
    private LenguasDAO dao;

    public LenguasController(LenguasView vista) {
        this.vista = vista;
        this.dao = new LenguasDAO();
    }

    // ================================
    // CARGAR TABLA EN LA VISTA
    // ================================
    public List<Lenguas> cargarDatosTabla() {
        return dao.obtenerTodos();
    }

    // ================================
    // AGREGAR REGISTRO
    // ================================
    public boolean agregar(Lenguas l) {
        return dao.agregar(l);
    }

    // ================================
    // ACTUALIZAR REGISTRO
    // ================================
    public boolean actualizar(Lenguas l) {
        return dao.actualizar(l);
    }

    // ================================
    // ELIMINAR REGISTRO
    // ================================
    public boolean eliminar(int entidad, int mun, int loc) {
        return dao.eliminar(entidad, mun, loc);
    }
}
