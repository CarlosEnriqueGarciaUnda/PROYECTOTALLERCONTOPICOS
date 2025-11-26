package controller;

import dao.MunicipiosDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Municipios;
import view.MunicipiosView;

public class MunicipiosController {

    private MunicipiosView view;
    private MunicipiosDAO dao;

    public MunicipiosController(MunicipiosView view) {
        this.view = view;
        this.dao = new MunicipiosDAO();
    }

    public void cargarTabla() {
        List<Municipios> lista = dao.listar();
        view.cargarTabla(lista);
    }

    public void agregar() {
        Municipios m = view.obtenerFormulario();
        if (m == null) return;

            if (dao.agregar(m)) {
            JOptionPane.showMessageDialog(view, "Municipio agregado correctamente");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al agregar municipio");
        }
    }

    public void actualizar() {
        Municipios m = view.obtenerFormulario();
        if (m == null) return;

        if (dao.actualizar(m)) {
            JOptionPane.showMessageDialog(view, "Municipio actualizado correctamente");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al actualizar municipio");
        }
    }

    public void eliminar() {
        String idEnt = view.getIdentidad();
        String idMun = view.getIdMunicipio();

        if (idEnt.isEmpty() || idMun.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro primero");
            return;
        }

        if (dao.eliminar(Integer.parseInt(idEnt), Integer.parseInt(idMun))) {
            JOptionPane.showMessageDialog(view, "Municipio eliminado");
            cargarTabla();
            view.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(view, "Error al eliminar");
        }
    }
}
