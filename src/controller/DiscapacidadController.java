package controller;

import view.DiscapacidadView;
import dao.DiscapacidadDAO;
import model.Discapacidad;
import java.util.List;
import javax.swing.JOptionPane;

public class DiscapacidadController {

    private DiscapacidadView view;
    private DiscapacidadDAO dao;

    public DiscapacidadController(DiscapacidadView view) {
        this.view = view;
        this.dao = new DiscapacidadDAO();
    }

    /**
     * Cargar datos iniciales en la tabla
     */
    public void cargarDatosIniciales() {
        List<Discapacidad> lista = dao.obtenerTodos();
        view.cargarTabla(lista);
        System.out.println("✔ Datos de discapacidad cargados.");
    }

    /**
     * AGREGAR registro
     */
    public void agregar(Discapacidad d) {
        if (dao.agregar(d)) {
            JOptionPane.showMessageDialog(view, "Registro agregado correctamente.");
            cargarDatosIniciales();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar. Verifique que la clave (entidad, mun, loc) no exista.");
        }
    }

    /**
     * ACTUALIZAR registro
     */
    public void actualizar(Discapacidad d) {
        if (dao.actualizar(d)) {
            JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
            cargarDatosIniciales();
        } else {
            JOptionPane.showMessageDialog(view, "No se pudo actualizar. Clave no encontrada.");
        }
    }

    /**
     * ELIMINAR registro por llave
     */
    public void eliminar(int entidad, int mun, int loc) {
        if (dao.eliminar(entidad, mun, loc)) {
            JOptionPane.showMessageDialog(view, "Registro eliminado.");
            cargarDatosIniciales();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al eliminar o registro no encontrado.");
        }
    }

}
