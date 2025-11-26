package controller;

import dao.ViviendaDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Vivienda;
import view.ViviendaView;

public class ViviendaController {

    private ViviendaView view;
    private ViviendaDAO dao;

    public ViviendaController(ViviendaView view) {
        this.view = view;
        this.dao = new ViviendaDAO();
    }

    public void cargarTabla() {
        List<Vivienda> lista = dao.listar();
        view.cargarTabla(lista);
    }

    public void agregar() {
        Vivienda v = view.obtenerFormulario();
        if (v == null) return;

        if (dao.insertar(v)) {
            JOptionPane.showMessageDialog(view, "Registro agregado correctamente");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar");
        }
    }

    public void actualizar() {
        Vivienda v = view.obtenerFormulario();
        if (v == null) return;

        if (dao.actualizar(v)) {
            JOptionPane.showMessageDialog(view, "Registro actualizado");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al actualizar");
        }
    }

    public void eliminar() {
        String entidad = view.getEntidad();
        String mun = view.getMun();
        String loc = view.getLoc();

        if (entidad.isEmpty() || mun.isEmpty() || loc.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro primero");
            return;
        }

        if (dao.eliminar(Integer.parseInt(entidad), Integer.parseInt(mun), Integer.parseInt(loc))) {
            JOptionPane.showMessageDialog(view, "Registro eliminado");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al eliminar");
        }
    }
}
