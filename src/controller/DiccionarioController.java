package controller;

import dao.DiccionarioDAO;
import model.Diccionario;
import view.DiccionarioView;
import java.util.List;
import javax.swing.JOptionPane;

public class DiccionarioController {

    private DiccionarioView view;
    private DiccionarioDAO dao;

    public DiccionarioController(DiccionarioView view) {
        this.view = view;
        this.dao = new DiccionarioDAO();
    }

    /**
     * Cargar datos iniciales en la tabla de la vista.
     */
    public void cargarDatosIniciales() {
        List<Diccionario> datos = dao.obtenerTodos();
        view.cargarTabla(datos);
    }

    /**
     * Agregar nuevo registro.
     */
    public void agregarRegistro(Diccionario d) {
        if (dao.agregar(d)) {
            JOptionPane.showMessageDialog(view, "Registro agregado correctamente.");
            cargarDatosIniciales();
            view.nuevo();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar registro. Verifique si la clave ya existe.");
        }
    }

    /**
     * Actualizar registro existente.
     */
    public void actualizarRegistro(Diccionario d) {
        if (dao.actualizar(d)) {
            JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
            cargarDatosIniciales();
        } else {
            JOptionPane.showMessageDialog(view, "Error al actualizar. No se encontró el registro.");
        }
    }

    /**
     * Eliminar un registro.
     */
    public void eliminarRegistro(String mnem) {
        if (dao.eliminar(mnem)) {
            JOptionPane.showMessageDialog(view, "Registro eliminado correctamente.");
            cargarDatosIniciales();
            view.nuevo();
        } else {
            JOptionPane.showMessageDialog(view, "No se encontró el registro o ocurrió un error.");
        }
    }
}
