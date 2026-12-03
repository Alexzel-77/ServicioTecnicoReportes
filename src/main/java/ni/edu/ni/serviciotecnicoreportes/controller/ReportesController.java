package ni.edu.ni.serviciotecnicoreportes.controller;

import ni.edu.ni.serviciotecnicoreportes.dao.ClienteDAO;
import ni.edu.ni.serviciotecnicoreportes.model.Cliente;
import ni.edu.ni.serviciotecnicoreportes.service.ReporteService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class ReportesController {

    @FXML
    private TextField txtIdCliente;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ReporteService reporteService = new ReporteService();

    @FXML
    private void onGenerarReporteGeneral() {
        try {
            reporteService.generarReporteGeneral();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de generación",
                    "No se pudo generar el reporte general:\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void onGenerarReportePorCliente() {
        String entrada = txtIdCliente.getText();

        if (entrada == null || entrada.trim().isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Parámetro requerido",
                    "Debe ingresar el ID del cliente.");
            return;
        }

        int idCliente;
        try {
            idCliente = Integer.parseInt(entrada.trim());
            if (idCliente <= 0) {
                mostrarAlerta(Alert.AlertType.WARNING, "Parámetro inválido",
                        "El ID del cliente debe ser un número entero positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Parámetro inválido",
                    "El ID del cliente debe ser un valor numérico entero.");
            return;
        }

        try {
            Cliente cliente = clienteDAO.buscarPorId(idCliente);
            if (cliente == null) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente no encontrado",
                        "No existe ningún cliente registrado con el ID " + idCliente + ".");
                return;
            }

            int totalOrdenes = clienteDAO.contarOrdenesPorCliente(idCliente);
            if (totalOrdenes == 0) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin órdenes registradas",
                        "El cliente " + cliente.getNombre() + " (ID: " + idCliente + ") no tiene órdenes de servicio registradas.");
                return;
            }

            reporteService.generarReportePorCliente(idCliente);

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión o reporte",
                    "Ocurrió un error al consultar la base de datos o generar el reporte:\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}