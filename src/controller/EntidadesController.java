package controller;

import dao.EntidadesDAO;
import model.Entidades;
import view.EntidadesView;
import java.util.List;
import javax.swing.JOptionPane;

public class EntidadesController {

    private final EntidadesView view;
    private final EntidadesDAO dao;

    public EntidadesController(EntidadesView view) {
        this.view = view;
        this.dao = new EntidadesDAO();
    }

    // ============================
    //   CARGAR DATOS EN TABLA
    // ============================
    public void cargarDatos() {
        List<Entidades> lista = dao.obtenerTodos();
        view.cargarTabla(lista);   // ← ahora SÍ existe este método
    }

    // ============================
    //   AGREGAR
    // ============================
    public void agregar() {
        try {
            Entidades e = obtenerDesdeFormulario();
            if (dao.agregar(e)) {
                JOptionPane.showMessageDialog(view, "Registro agregado.");
                cargarDatos();
                view.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(view, "Error al agregar (ID duplicado).");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    // ============================
    //   ACTUALIZAR
    // ============================
    public void actualizar() {
        try {
            Entidades e = obtenerDesdeFormulario();
            if (dao.actualizar(e)) {
                JOptionPane.showMessageDialog(view, "Registro actualizado.");
                cargarDatos();
            } else {
                JOptionPane.showMessageDialog(view, "No se encontró el registro.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    // ============================
    //   ELIMINAR
    // ============================
    public void eliminar() {
        try {
            int identidad = Integer.parseInt(view.getIdentidad());

            if (dao.eliminar(identidad)) {
                JOptionPane.showMessageDialog(view, "Registro eliminado.");
                cargarDatos();
                view.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(view, "No existe ese ID.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    // ============================
    //  LEER DATOS DEL FORMULARIO
    // ============================
    private Entidades obtenerDesdeFormulario() {
        int identidad = Integer.parseInt(view.getIdentidad());
        String nombre = view.getNomEntidad();
        int pobTot = Integer.parseInt(view.getPobTot());
        int pobFem = Integer.parseInt(view.getPobFem());
        int pobMas = Integer.parseInt(view.getPobMas());

        return new Entidades(identidad, nombre, pobTot, pobFem, pobMas);
    }
}
