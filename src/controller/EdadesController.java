package controller;

import view.EdadesView;
import dao.EdadesDAO;
import model.Edades;
import java.util.List;
import javax.swing.JOptionPane;

public class EdadesController {

    private EdadesView view;
    private EdadesDAO dao;

    public EdadesController(EdadesView view) {
        this.view = view;
        this.dao = new EdadesDAO();
    }

    /**
     * Cargar datos iniciales desde la BD hacia la tabla de la vista.
     */
    public void cargarDatosIniciales() {
        List<Edades> lista = dao.obtenerTodos();
        view.cargarTabla(lista);
        System.out.println("✔ Datos de Edades cargados correctamente.");
    }

    /**
     * Agregar nuevo registro.
     */
    public void agregarRegistro(Edades edades) {
        if (dao.agregar(edades)) {
            JOptionPane.showMessageDialog(view, "Registro agregado exitosamente.");
            cargarDatosIniciales();
            view.nuevo();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar. Verifique si la clave ya existe.");
        }
    }

    /**
     * Actualizar registro.
     */
    public void actualizarRegistro(Edades edades) {
        if (dao.actualizar(edades)) {
            JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
            cargarDatosIniciales();
        } else {
            JOptionPane.showMessageDialog(view, "No se encontró el registro para actualizar.");
        }
    }

    /**
     * Eliminar registro.
     */
    public void eliminarRegistro(int entidad, int mun, int loc) {
        if (dao.eliminar(entidad, mun, loc)) {
            JOptionPane.showMessageDialog(view, "Registro eliminado.");
            cargarDatosIniciales();
            view.nuevo();
        } else {
            JOptionPane.showMessageDialog(view, "Error al eliminar. Verifique que el registro exista.");
        }
    }
}
