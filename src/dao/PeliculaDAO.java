package dao;

import config.ConexionDB;
import model.Pelicula;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {

    public List<Pelicula> obtenerPeliculas() throws SQLException {
        List<Pelicula> peliculas = new ArrayList<>();
        String sql = "SELECT id, titulo, precio_boleto, ruta_imagen FROM peliculas";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                peliculas.add(
                    new Pelicula(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getDouble("precio_boleto"),
                        rs.getString("ruta_imagen")
                    )
                );
                
            }
        }
        return peliculas;
    }
}
