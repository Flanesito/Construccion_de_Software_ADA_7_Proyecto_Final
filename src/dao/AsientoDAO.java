package dao;

import config.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsientoDAO {

    public List<String> obtenerAsientosOcupados(int idPelicula) throws SQLException {
        List<String> asientosOcupados = new ArrayList<>();
        String sql = "SELECT codigo_asiento FROM asientos_reservados WHERE id_pelicula = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPelicula);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    asientosOcupados.add(rs.getString("codigo_asiento"));
                }
            }
        }
        return asientosOcupados;
    }

    public void reservarAsiento(int idPelicula, String codigoAsiento) throws SQLException {
        String sql = "INSERT INTO asientos_reservados (id_pelicula, codigo_asiento) VALUES (?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPelicula);
            ps.setString(2, codigoAsiento);
            ps.executeUpdate();
        }
    }

}
