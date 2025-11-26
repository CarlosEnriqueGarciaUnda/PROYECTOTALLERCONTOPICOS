package controller;

import view.AnalfabetismoView;
import dao.AnalfabetismoDAO;
import model.Analfabetismo;
import java.util.List;
import javax.swing.JOptionPane;

public class AnalfabetismoController {
    
    private AnalfabetismoView view;
    private AnalfabetismoDAO dao;

    public AnalfabetismoController(AnalfabetismoView view) {
        this.view = view;
        this.dao = new AnalfabetismoDAO();
    }

    /**
     * Carga los datos desde el DAO y los envía a la Vista para mostrarlos.
     */
    public void cargarDatosIniciales() {
        List<Analfabetismo> datos = dao.obtenerTodos();
        view.cargarTabla(datos);
        System.out.println("✔ Datos cargados correctamente a la vista.");
    }
    
    /**
     * Procesa la solicitud de agregar un nuevo registro.
     */
    public void agregarRegistro(Analfabetismo analfabetismo) {
        if (dao.agregar(analfabetismo)) {
            JOptionPane.showMessageDialog(view, "Registro agregado exitosamente.");
            cargarDatosIniciales();
            view.nuevo(); // Limpia los campos de la vista
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar el registro. Revise si la clave ya existe.");
        }
    }

    /**
     * Procesa la solicitud de actualización.
     */
    public void actualizarRegistro(Analfabetismo analfabetismo) {
        if (dao.actualizar(analfabetismo)) {
            JOptionPane.showMessageDialog(view, "Registro modificado exitosamente.");
            cargarDatosIniciales();
        } else {
            JOptionPane.showMessageDialog(view, "Error al modificar el registro. No se encontró la clave.");
        }
    }
    
    /**
     * Procesa la solicitud de eliminación.
     */
    public void eliminarRegistro(int entidad, int mun, int loc) {
        if (dao.eliminar(entidad, mun, loc)) {
            JOptionPane.showMessageDialog(view, "Registro eliminado correctamente.");
            cargarDatosIniciales(); 
            view.nuevo();
        } else {
            JOptionPane.showMessageDialog(view, "No se encontró el registro o hubo un error al eliminar.");
        }
    }
}
