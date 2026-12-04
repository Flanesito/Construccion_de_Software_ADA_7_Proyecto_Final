package gui;

import service.CineService;
import javax.swing.*;
import java.awt.*;
import model.Pelicula;

public class MenuPrincipal extends JFrame {
    private CineService cineService;
    private CardLayout cardLayout;
    private PanelAsientos panelAsientos;
    private PanelReportes panelReportes;
    private JPanel contenedorVistas;

    public MenuPrincipal() {
        this.cineService = new CineService();
        configurarVentana();
        inicializarVistas();
    }

    private void configurarVentana() {
        setTitle("Sistema de Cine");
        setSize(900, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarVistas() {
        cardLayout = new CardLayout();
        contenedorVistas = new JPanel(cardLayout);

        contenedorVistas.add(crearPanelMenu(), "MENU");
        // Aqui registramos CARTELERA, DULCERIA y REPORTES 

        add(contenedorVistas);
        mostrarVista("MENU");

        contenedorVistas.add(new PanelCartelera(cineService, this), "CARTELERA");

        panelAsientos = new PanelAsientos(cineService, this);
        contenedorVistas.add(panelAsientos, "ASIENTOS");

        contenedorVistas.add(new PanelDulceria(cineService, this), "DULCERIA");

        panelReportes = new PanelReportes(cineService, this);
        contenedorVistas.add(panelReportes, "REPORTES");
    }

    private JPanel crearPanelMenu() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(EstilosUI.AZUL_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 120, 60, 120));

        JLabel titulo = new JLabel("CINE PREMIER", SwingConstants.CENTER);
        titulo.setFont(EstilosUI.FUENTE_TITULO);
        titulo.setForeground(EstilosUI.DORADO_SUTIL);
        panel.add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 18, 18));
        panelBotones.setBackground(EstilosUI.AZUL_FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        JButton btnCartelera = EstilosUI.crearBoton("Cartelera y Boletos");
        JButton btnDulceria = EstilosUI.crearBoton("Dulceria");
        JButton btnReportes = EstilosUI.crearBoton("Reporte de Ventas");

        btnCartelera.addActionListener(e -> mostrarVista("CARTELERA"));
        btnDulceria.addActionListener(e -> mostrarVista("DULCERIA"));
        btnReportes.addActionListener(e -> {
            panelReportes.cargarVentas();
            mostrarVista("REPORTES");
        });
        
        panelBotones.add(btnCartelera);
        panelBotones.add(btnDulceria);
        panelBotones.add(btnReportes);
        panel.add(panelBotones, BorderLayout.CENTER);

        return panel;
    }

    public void mostrarVista(String nombreVista) {
        cardLayout.show(contenedorVistas, nombreVista);
    }

    public void abrirSala(Pelicula pelicula) {
        panelAsientos.cargarSala(pelicula);
        mostrarVista("ASIENTOS");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

}