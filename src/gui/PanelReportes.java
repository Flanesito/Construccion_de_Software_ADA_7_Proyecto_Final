package gui;

import model.Venta;
import service.CineService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PanelReportes extends JPanel {
    private CineService cineService;
    private MenuPrincipal menuPrincipal;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotalRecaudado;

    public PanelReportes(CineService cineService, MenuPrincipal menuPrincipal) {
        this.cineService = cineService;
        this.menuPrincipal = menuPrincipal;
        setLayout(new BorderLayout(15, 15));
        setBackground(EstilosUI.AZUL_FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        inicializarEncabezado();
        inicializarTabla();
        inicializarPie();
    }

    private void inicializarEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstilosUI.AZUL_FONDO);

        JButton btnVolver = EstilosUI.crearBoton("<- Volver al Menu");
        btnVolver.addActionListener(e -> menuPrincipal.mostrarVista("MENU"));

        JLabel titulo = new JLabel("REPORTE DE VENTAS", SwingConstants.CENTER);
        titulo.setFont(EstilosUI.FUENTE_TITULO);
        titulo.setForeground(EstilosUI.DORADO_SUTIL);

        header.add(btnVolver, BorderLayout.WEST);
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
    }

    private void inicializarTabla() {
        String[] columnas = {"ID", "Cliente", "Fecha y Hora", "Detalle", "Total"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabla = new JTable(modeloTabla);
        tabla.setBackground(EstilosUI.AZUL_TARJETA);
        tabla.setForeground(EstilosUI.TEXTO_CLARO);
        tabla.setFont(EstilosUI.FUENTE_NORMAL);
        tabla.setRowHeight(28);
        tabla.getTableHeader().setBackground(EstilosUI.AZUL_FONDO);
        tabla.getTableHeader().setForeground(EstilosUI.DORADO_SUTIL);
        tabla.getTableHeader().setFont(EstilosUI.FUENTE_BOTON);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(EstilosUI.AZUL_FONDO);
        scroll.setBorder(BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1));
        add(scroll, BorderLayout.CENTER);
    }

    private void inicializarPie() {
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        pie.setBackground(EstilosUI.AZUL_TARJETA);
        pie.setBorder(BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1));

        lblTotalRecaudado = new JLabel("Total Recaudado: $0.00");
        lblTotalRecaudado.setFont(EstilosUI.FUENTE_BOTON);
        lblTotalRecaudado.setForeground(EstilosUI.DORADO_SUTIL);

        pie.add(lblTotalRecaudado);
        add(pie, BorderLayout.SOUTH);
    }

    public void cargarVentas() {
        modeloTabla.setRowCount(0);
        double totalGeneral = 0.0;

        try {
            List<Venta> ventas = cineService.obtenerVentas();
            for (Venta venta : ventas) {
                modeloTabla.addRow(new Object[]{
                    venta.getIdentificador(),
                    venta.getCliente(),
                    venta.getFechaHora(),
                    venta.getDetalle(),
                    String.format("$%.2f", venta.getTotal())
                });
                totalGeneral += venta.getTotal();
            }
            lblTotalRecaudado.setText(String.format("Total Recaudado: $%.2f", totalGeneral));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar el reporte: " + e.getMessage(),
                "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }
}