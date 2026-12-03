package ni.edu.ni.serviciotecnicoreportes.dao;

import ni.edu.ni.serviciotecnicoreportes.config.DatabaseConnection;
import ni.edu.ni.serviciotecnicoreportes.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {

    public Cliente buscarPorId(int idCliente) throws Exception {
        String sql = "SELECT id_cliente, nombre, telefono, correo FROM servicios.clientes WHERE id_cliente = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );
                }
            }
        }
        return null;
    }

    public int contarOrdenesPorCliente(int idCliente) throws Exception {
        String sql = "SELECT COUNT(*) FROM servicios.ordenes_servicio WHERE id_cliente = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
}