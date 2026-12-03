package dao;

import config.ConexionDB;
import model.ProductoDulceria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDulceriaDAO {
    
    public List<ProductoDulceria> obtenerProductosDulceria() throws SQLException {
        List<ProductoDulceria> productosDulceria = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion, precio FROM productos_dulceria";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                productosDulceria.add(
                    new ProductoDulceria(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio")
                    )
                );
                
            }
        }
        return productosDulceria;
    }
}
