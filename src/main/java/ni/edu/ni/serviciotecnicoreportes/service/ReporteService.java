package ni.edu.ni.serviciotecnicoreportes.service;

import ni.edu.ni.serviciotecnicoreportes.config.DatabaseConnection;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteService {

    public void generarReporteGeneral() throws Exception {
        generarYMostrar("/reports/reporte_general.jrxml", new HashMap<>(), "Reporte General de Órdenes");
    }

    public void generarReportePorCliente(int idCliente) throws Exception {
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("P_ID_CLIENTE", idCliente);
        generarYMostrar("/reports/reporte_por_cliente.jrxml", parametros, "Órdenes del Cliente #" + idCliente);
    }

    private void generarYMostrar(String rutaJrxml, Map<String, Object> parametros, String tituloVentana) throws Exception {
        try (InputStream reportStream = getClass().getResourceAsStream(rutaJrxml);
             Connection conn = DatabaseConnection.getConnection()) {

            if (reportStream == null) {
                throw new RuntimeException("No se encontró la plantilla del reporte: " + rutaJrxml);
            }

            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, conn);

            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setTitle(tituloVentana);
            viewer.setVisible(true);
        }
    }
}