package dao;

import config.ConexionDB;
import model.Venta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {
    public void registrarVenta(Venta venta) throws SQLException {
        String sql = "INSERT INTO ventas (cliente, detalle, total) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, venta.getCliente());
            ps.setString(2, venta.getDetalle());
            ps.setDouble(3, venta.getTotal());
            ps.executeUpdate();
        }
    }

    public List<Venta> obtenerVentas() throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        // Orden descendente para mostrar las ventas mas recientes al principio del reporte
        String sql = "SELECT id, cliente, fecha_hora, detalle, total FROM ventas ORDER BY fecha_hora DESC";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ventas.add(
                    new Venta(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("fecha_hora"),
                        rs.getString("detalle"),
                        rs.getDouble("total")
                    )
                );
            }
        }
        return ventas;
    }
}
