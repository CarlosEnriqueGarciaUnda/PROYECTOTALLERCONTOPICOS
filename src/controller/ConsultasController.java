package controller;

import dao.ConsultasDAO;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import view.ConsultasView;

public class ConsultasController {

    private ConsultasView view;
    private ConsultasDAO dao;

    public ConsultasController(ConsultasView view) {
        this.view = view;
        this.dao = new ConsultasDAO();
    }

    // 👉 ESTE MÉTODO FALTABA Y POR ESO TE DABA ERROR
    public ConsultasDAO getDAO() {
        return dao;
    }

    public void ejecutarConsulta() {
        int num = view.getConsultaSeleccionada();
        if (num <= 0) return;

        List<Object[]> datos = dao.ejecutarConsulta(num);
        String[] columnas = dao.getColumnas(num);

        DefaultTableModel model = new DefaultTableModel(columnas, 0);

        for (Object[] fila : datos) {
            model.addRow(fila);
        }

        view.getTablaResultados().setModel(model);
    }
}
