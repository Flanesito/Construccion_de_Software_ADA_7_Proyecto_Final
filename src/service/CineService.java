package service;

import dao.AsientoDAO;
import dao.PeliculaDAO;
import dao.ProductoDulceriaDAO;
import dao.VentaDAO;
import model.Boleto;
import model.Pelicula;
import model.ProductoDulceria;
import model.Venta;
import java.sql.SQLException;
import java.util.List;

public class CineService {
    private PeliculaDAO peliculaDAO = new PeliculaDAO();
    private ProductoDulceriaDAO productoDAO = new ProductoDulceriaDAO();
    private AsientoDAO asientoDAO = new AsientoDAO();
    private VentaDAO ventaDAO = new VentaDAO();

    public List<Pelicula> obtenerPeliculas() throws SQLException {
        return peliculaDAO.obtenerPeliculas();
    }

    public List<ProductoDulceria> obtenerProductosDulceria() throws SQLException {
        return productoDAO.obtenerProductosDulceria();
    }

    public List<String> obtenerAsientosOcupados(int idPelicula) throws SQLException {
        return asientoDAO.obtenerAsientosOcupados(idPelicula);
    }

    public List<Venta> obtenerVentas() throws SQLException {
        return ventaDAO.obtenerVentas();
    }

    public double calcularTotal(int cantidadBoletos, double precioBoleto, List<ProductoDulceria> productos) {
        double total = cantidadBoletos * precioBoleto;

        if (productos != null) {
            for (ProductoDulceria producto : productos) {
                total += producto.getPrecio();
            }
        }
        return total;
    }

    public void procesarCompra(String cliente, Pelicula pelicula, List<String> asientos,
                               List<ProductoDulceria> productos) throws SQLException {
        validarDatosCompra(cliente, pelicula, asientos);

        for (String asiento : asientos) {
            asientoDAO.reservarAsiento(pelicula.getIdentificador(), asiento);
        }

        double total = calcularTotal(asientos.size(), pelicula.getPrecioBoleto(), productos);
        String detalle = construirDetalle(pelicula, asientos, productos);
        ventaDAO.registrarVenta(new Venta(cliente.trim(), detalle, total));
    }

    private void validarDatosCompra(String cliente, Pelicula pelicula, List<String> asientos) {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (pelicula == null || asientos == null || asientos.isEmpty()) {
            throw new IllegalArgumentException("Debes seleccionar una pelicula y al menos un asiento.");
        }

        for (String asiento : asientos) {
            Boleto boleto = new Boleto(pelicula.getTitulo(), asiento, pelicula.getPrecioBoleto());
            if (!boleto.esBoletoValido()) {
                throw new IllegalArgumentException("Boleto invalido para el asiento: " + asiento);
            }
        }
    }

    private String construirDetalle(Pelicula pelicula, List<String> asientos, List<ProductoDulceria> productos) {
        StringBuilder detalle = new StringBuilder();
        detalle.append(pelicula.getTitulo())
               .append(" | ")
               .append(asientos.size())
               .append(" boleto(s): ")
               .append(String.join(", ", asientos));

        if (productos != null && !productos.isEmpty()) {
            detalle.append(" | Dulceria: ");
            for (int i = 0; i < productos.size(); i++) {
                detalle.append(productos.get(i).getNombre());
                if (i < productos.size() - 1) {
                    detalle.append(", ");
                }
            }
        }
        return detalle.toString();
    }

    public void procesarCompraDulceria(String cliente, List<ProductoDulceria> productos) throws SQLException {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (productos == null || productos.isEmpty()) {
            throw new IllegalArgumentException("Debes seleccionar al menos un producto de dulceria.");
        }

        double total = calcularTotal(0, 0.0, productos);
        StringBuilder detalle = new StringBuilder("Solo Dulceria: ");
        for (int i = 0; i < productos.size(); i++) {
            detalle.append(productos.get(i).getNombre());
            if (i < productos.size() - 1) {
                detalle.append(", ");
            }
        }
        ventaDAO.registrarVenta(new Venta(cliente.trim(), detalle.toString(), total));
    }
}