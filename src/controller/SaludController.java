package controller;

import dao.SaludDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Salud;
import view.SaludView;

public class SaludController {

    private SaludView view;
    private SaludDAO dao;

    public SaludController(SaludView view) {
        this.view = view;
        this.dao = new SaludDAO();
    }

    public void cargarTabla() {
        List<Salud> lista = dao.listar();
        view.cargarTabla(lista);
    }

    public void agregar() {
        Salud s = view.obtenerFormulario();
        if (s == null) return;

        if (dao.agregar(s)) {
            JOptionPane.showMessageDialog(view, "Registro agregado correctamente");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar");
        }
    }

    public void actualizar() {
        Salud s = view.obtenerFormulario();
        if (s == null) return;

        if (dao.actualizar(s)) {
            JOptionPane.showMessageDialog(view, "Registro actualizado correctamente");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al actualizar");
        }
    }

    public void eliminar() {
        String ent = view.getEntidad();
        String mun = view.getMun();
        String loc = view.getLoc();

        if (ent.isEmpty() || mun.isEmpty() || loc.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        if (dao.eliminar(
                Integer.parseInt(ent),
                Integer.parseInt(mun),
                Integer.parseInt(loc))) {

            JOptionPane.showMessageDialog(view, "Registro eliminado");
            cargarTabla();
            view.limpiarCampos();

        } else {
            JOptionPane.showMessageDialog(view, "Error al eliminar");
        }
    }
}
