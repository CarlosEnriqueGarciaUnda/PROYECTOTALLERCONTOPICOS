package controller;

import view.LocalidadesView;
import dao.LocalidadesDAO;
import model.Localidades;
import java.util.List;
import javax.swing.JOptionPane;

public class LocalidadesController {

    private LocalidadesView view;
    private LocalidadesDAO dao;

    public LocalidadesController(LocalidadesView view) {
        this.view = view;
        this.dao = new LocalidadesDAO();
    }

    /**
     * Cargar datos iniciales en la tabla
     */
    public void cargarDatosIniciales() {
        List<Localidades> lista = dao.obtenerTodos();
        view.cargarTabla(lista);
        System.out.println("✔ Datos de Localidades cargados.");
    }

    /**
     * AGREGAR registro (la vista proporciona los datos)
     */
    public void agregar() {
        try {
            Localidades l = view.obtenerDatosFormulario();

            if (dao.agregar(l)) {
                JOptionPane.showMessageDialog(view, "Registro agregado correctamente.");
                cargarDatosIniciales();
                view.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(view, "Error al agregar. La clave ya existe.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Datos inválidos. Revise los campos.");
        }
    }

    /**
     * ACTUALIZAR registro
     */
    public void actualizar() {
        try {
            Localidades l = view.obtenerDatosFormulario();

            if (dao.actualizar(l)) {
                JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
                cargarDatosIniciales();
            } else {
                JOptionPane.showMessageDialog(view, "No se pudo actualizar. Clave no encontrada.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Datos inválidos. Revise los campos.");
        }
    }

    /**
     * ELIMINAR registro
     */
    public void eliminar() {
        try {
            int identidad = Integer.parseInt(view.getTxtIdentidad());
            int idMunicipio = Integer.parseInt(view.getTxtIdMunicipio());
            int idLocalidad = Integer.parseInt(view.getTxtIdLocalidad());

            if (dao.eliminar(identidad, idMunicipio, idLocalidad)) {
                JOptionPane.showMessageDialog(view, "Registro eliminado.");
                cargarDatosIniciales();
                view.limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(view, "Error al eliminar. Registro no encontrado.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Debe seleccionar un registro válido.");
        }
    }
}
