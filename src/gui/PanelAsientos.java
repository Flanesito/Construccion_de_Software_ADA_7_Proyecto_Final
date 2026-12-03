package gui;

import model.Pelicula;
import service.CineService;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PanelAsientos extends JPanel {
    private static final Color COLOR_DISPONIBLE = new Color(34, 139, 87);
    private static final Color COLOR_OCUPADO = new Color(165, 42, 42);

    private CineService cineService;
    private MenuPrincipal menuPrincipal;
    private Pelicula peliculaActual;
    private List<String> asientosSeleccionados = new ArrayList<>();

    private JLabel lblTitulo;
    private JLabel lblTotal;
    private JTextField txtCliente;
    private JPanel panelMatriz;

    public PanelAsientos(CineService cineService, MenuPrincipal menuPrincipal) {
        this.cineService = cineService;
        this.menuPrincipal = menuPrincipal;
        setLayout(new BorderLayout(15, 15));
        setBackground(EstilosUI.AZUL_FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        inicializarEncabezado();
        inicializarMatriz();
        inicializarPieCompra();
    }

    private void inicializarEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstilosUI.AZUL_FONDO);

        JButton btnVolver = EstilosUI.crearBoton("<- Cartelera");
        btnVolver.addActionListener(e -> menuPrincipal.mostrarVista("CARTELERA"));

        lblTitulo = new JLabel("SALA", SwingConstants.CENTER);
        lblTitulo.setFont(EstilosUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstilosUI.DORADO_SUTIL);

        header.add(btnVolver, BorderLayout.WEST);
        header.add(lblTitulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
    }

    private void inicializarMatriz() {
        panelMatriz = new JPanel(new GridLayout(5, 5, 12, 12));
        panelMatriz.setBackground(EstilosUI.AZUL_FONDO);
        panelMatriz.setBorder(BorderFactory.createEmptyBorder(15, 80, 15, 80));
        add(panelMatriz, BorderLayout.CENTER);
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

    public void cargarSala(Pelicula pelicula) {
        this.peliculaActual = pelicula;
        this.asientosSeleccionados.clear();
        txtCliente.setText("");
        lblTitulo.setText("SALA - " + pelicula.getTitulo());
        actualizarTotal();

        panelMatriz.removeAll();
        try {
            List<String> ocupados = cineService.obtenerAsientosOcupados(pelicula.getIdentificador());
            char[] filas = {'A', 'B', 'C', 'D', 'E'};

            for (char fila : filas) {
                for (int col = 1; col <= 5; col++) {
                    String codigo = fila + String.valueOf(col);
                    panelMatriz.add(crearBotonAsiento(codigo, ocupados.contains(codigo)));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar asientos: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        panelMatriz.revalidate();
        panelMatriz.repaint();
    }

    private JButton crearBotonAsiento(String codigo, boolean ocupado) {
        JButton btn = new JButton(codigo);
        btn.setFont(EstilosUI.FUENTE_BOTON);
        btn.setFocusPainted(false);
        btn.setOpaque(true);

        if (ocupado) {
            btn.setBackground(COLOR_OCUPADO);
            btn.setForeground(EstilosUI.TEXTO_CLARO);
            btn.setEnabled(false);
        } else {
            btn.setBackground(COLOR_DISPONIBLE);
            btn.setForeground(EstilosUI.TEXTO_CLARO);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> alternarAsiento(btn, codigo));
        }
        return btn;
    }

    private void alternarAsiento(JButton btn, String codigo) {
        if (asientosSeleccionados.contains(codigo)) {
            asientosSeleccionados.remove(codigo);
            btn.setBackground(COLOR_DISPONIBLE);
            btn.setForeground(EstilosUI.TEXTO_CLARO);
        } else {
            asientosSeleccionados.add(codigo);
            btn.setBackground(EstilosUI.DORADO_SUTIL);
            btn.setForeground(EstilosUI.AZUL_FONDO);
        }
        actualizarTotal();
    }

    private void actualizarTotal() {
        double total = cineService.calcularTotal(
            asientosSeleccionados.size(),
            peliculaActual.getPrecioBoleto(),
            Collections.emptyList()
        );
        lblTotal.setText(String.format("Total: $%.2f", total));
    }

    private void confirmarCompra() {
        try {
            cineService.procesarCompra(
                txtCliente.getText(),
                peliculaActual,
                asientosSeleccionados,
                Collections.emptyList()
            );
            JOptionPane.showMessageDialog(this, "Compra registrada con exito.");
            cargarSala(peliculaActual);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Datos incompletos", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo completar la compra.\nDetalle: " + e.getMessage(),
                "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }
}