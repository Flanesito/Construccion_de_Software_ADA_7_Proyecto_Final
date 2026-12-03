package gui;

import model.ProductoDulceria;
import service.CineService;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PanelDulceria extends JPanel {
    private CineService cineService;
    private MenuPrincipal menuPrincipal;
    private List<ProductoDulceria> carrito = new ArrayList<>();

    private JPanel panelProductos;
    private DefaultListModel<String> modeloCarrito;
    private JTextField txtCliente;
    private JLabel lblTotal;

    public PanelDulceria(CineService cineService, MenuPrincipal menuPrincipal) {
        this.cineService = cineService;
        this.menuPrincipal = menuPrincipal;
        setLayout(new BorderLayout(15, 15));
        setBackground(EstilosUI.AZUL_FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        inicializarEncabezado();
        inicializarCentro();
        inicializarPieCompra();
        cargarProductos();
    }

    private void inicializarEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstilosUI.AZUL_FONDO);

        JButton btnVolver = EstilosUI.crearBoton("<- Volver al Menu");
        btnVolver.addActionListener(e -> menuPrincipal.mostrarVista("MENU"));

        JLabel titulo = new JLabel("DULCERIA", SwingConstants.CENTER);
        titulo.setFont(EstilosUI.FUENTE_TITULO);
        titulo.setForeground(EstilosUI.DORADO_SUTIL);

        header.add(btnVolver, BorderLayout.WEST);
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
    }

    private void inicializarCentro() {
        JPanel centro = new JPanel(new BorderLayout(20, 0));
        centro.setBackground(EstilosUI.AZUL_FONDO);

        panelProductos = new JPanel(new GridLayout(0, 2, 15, 15));
        panelProductos.setBackground(EstilosUI.AZUL_FONDO);
        JScrollPane scrollProductos = new JScrollPane(panelProductos);
        scrollProductos.setBorder(null);
        scrollProductos.getViewport().setBackground(EstilosUI.AZUL_FONDO);

        modeloCarrito = new DefaultListModel<>();
        JList<String> listaCarrito = new JList<>(modeloCarrito);
        listaCarrito.setBackground(EstilosUI.AZUL_TARJETA);
        listaCarrito.setForeground(EstilosUI.TEXTO_CLARO);
        listaCarrito.setFont(EstilosUI.FUENTE_NORMAL);

        JPanel panelCarrito = new JPanel(new BorderLayout(8, 8));
        panelCarrito.setPreferredSize(new Dimension(250, 0));
        panelCarrito.setBackground(EstilosUI.AZUL_TARJETA);
        panelCarrito.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblCarrito = new JLabel("Tu Carrito", SwingConstants.CENTER);
        lblCarrito.setFont(EstilosUI.FUENTE_BOTON);
        lblCarrito.setForeground(EstilosUI.DORADO_SUTIL);

        JButton btnVaciar = EstilosUI.crearBoton("Vaciar");
        btnVaciar.addActionListener(e -> limpiarCarrito());

        panelCarrito.add(lblCarrito, BorderLayout.NORTH);
        panelCarrito.add(new JScrollPane(listaCarrito), BorderLayout.CENTER);
        panelCarrito.add(btnVaciar, BorderLayout.SOUTH);

        centro.add(scrollProductos, BorderLayout.CENTER);
        centro.add(panelCarrito, BorderLayout.EAST);
        add(centro, BorderLayout.CENTER);
    }

    private void inicializarPieCompra() {
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        pie.setBackground(EstilosUI.AZUL_TARJETA);
        pie.setBorder(BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1));

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setForeground(EstilosUI.TEXTO_CLARO);
        lblCliente.setFont(EstilosUI.FUENTE_NORMAL);

        txtCliente = new JTextField(16);
        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setForeground(EstilosUI.DORADO_SUTIL);
        lblTotal.setFont(EstilosUI.FUENTE_BOTON);

        JButton btnConfirmar = EstilosUI.crearBoton("Confirmar Compra");
        btnConfirmar.addActionListener(e -> confirmarCompra());

        pie.add(lblCliente);
        pie.add(txtCliente);
        pie.add(lblTotal);
        pie.add(btnConfirmar);
        add(pie, BorderLayout.SOUTH);
    }

    private void cargarProductos() {
        try {
            List<ProductoDulceria> productos = cineService.obtenerProductosDulceria();
            for (ProductoDulceria producto : productos) {
                panelProductos.add(crearTarjetaProducto(producto));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar dulceria: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel crearTarjetaProducto(ProductoDulceria producto) {
        JPanel tarjeta = new JPanel(new BorderLayout(8, 8));
        tarjeta.setBackground(EstilosUI.AZUL_TARJETA);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel lblInfo = new JLabel(
            "<html><center><b>" + producto.getNombre() + "</b><br>$" + producto.getPrecio() + "</center></html>",
            SwingConstants.CENTER
        );
        lblInfo.setFont(EstilosUI.FUENTE_NORMAL);
        lblInfo.setForeground(EstilosUI.TEXTO_CLARO);

        JButton btnAgregar = EstilosUI.crearBoton("+ Agregar");
        btnAgregar.addActionListener(e -> {
            carrito.add(producto);
            modeloCarrito.addElement(producto.getNombre() + " - $" + producto.getPrecio());
            actualizarTotal();
        });

        tarjeta.add(lblInfo, BorderLayout.CENTER);
        tarjeta.add(btnAgregar, BorderLayout.SOUTH);
        return tarjeta;
    }

    private void actualizarTotal() {
        double total = cineService.calcularTotal(0, 0.0, carrito);
        lblTotal.setText(String.format("Total: $%.2f", total));
    }

    private void limpiarCarrito() {
        carrito.clear();
        modeloCarrito.clear();
        actualizarTotal();
    }

    private void confirmarCompra() {
        try {
            cineService.procesarCompraDulceria(txtCliente.getText(), carrito);
            JOptionPane.showMessageDialog(this, "Compra de dulceria registrada con exito.");
            txtCliente.setText("");
            limpiarCarrito();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Datos incompletos", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al registrar compra: " + e.getMessage(),
                "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }
}