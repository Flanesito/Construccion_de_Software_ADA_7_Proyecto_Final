package gui;

import model.Pelicula;
import service.CineService;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.SQLException;
import java.util.List;

public class PanelCartelera extends JPanel {
    private CineService cineService;
    private MenuPrincipal menuPrincipal;
    private JPanel panelTarjetas;

    public PanelCartelera(CineService cineService, MenuPrincipal menuPrincipal) {
        this.cineService = cineService;
        this.menuPrincipal = menuPrincipal;
        setLayout(new BorderLayout(15, 15));
        setBackground(EstilosUI.AZUL_FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        inicializarEncabezado();
        inicializarCuadricula();
        cargarPeliculas();
    }

    private void inicializarEncabezado() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstilosUI.AZUL_FONDO);

        JButton btnVolver = EstilosUI.crearBoton("<- Volver al Menu");
        btnVolver.addActionListener(e -> menuPrincipal.mostrarVista("MENU"));

        JLabel titulo = new JLabel("CARTELERA DISPONIBLE", SwingConstants.CENTER);
        titulo.setFont(EstilosUI.FUENTE_TITULO);
        titulo.setForeground(EstilosUI.DORADO_SUTIL);

        header.add(btnVolver, BorderLayout.WEST);
        header.add(titulo, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
    }

    private void inicializarCuadricula() {
        panelTarjetas = new JPanel(new GridLayout(0, 3, 20, 20));
        panelTarjetas.setBackground(EstilosUI.AZUL_FONDO);

        JScrollPane scroll = new JScrollPane(panelTarjetas);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(EstilosUI.AZUL_FONDO);
        add(scroll, BorderLayout.CENTER);
    }

    private void cargarPeliculas() {
        try {
            List<Pelicula> peliculas = cineService.obtenerPeliculas();
            for (Pelicula pelicula : peliculas) {
                panelTarjetas.add(crearTarjetaPelicula(pelicula));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo cargar la cartelera. Verifica que XAMPP este activo.\nDetalle: " + e.getMessage(),
                "Error de conexion",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private JPanel crearTarjetaPelicula(Pelicula pelicula) {
        JPanel tarjeta = new JPanel(new BorderLayout(8, 8));
        tarjeta.setBackground(EstilosUI.AZUL_TARJETA);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(EstilosUI.DORADO_SUTIL, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel lblImagen = crearEtiquetaImagen(pelicula.getRutaImagen());
        JLabel lblInfo = new JLabel(
            "<html><center><b>" + pelicula.getTitulo() + "</b><br>$" + pelicula.getPrecioBoleto() + "</center></html>",
            SwingConstants.CENTER
        );
        lblInfo.setFont(EstilosUI.FUENTE_NORMAL);
        lblInfo.setForeground(EstilosUI.TEXTO_CLARO);

        JButton btnSeleccionar = EstilosUI.crearBoton("Seleccionar Asientos");
        btnSeleccionar.addActionListener(evento -> menuPrincipal.abrirSala(pelicula));

        tarjeta.add(lblImagen, BorderLayout.NORTH);
        tarjeta.add(lblInfo, BorderLayout.CENTER);
        tarjeta.add(btnSeleccionar, BorderLayout.SOUTH);
        return tarjeta;
    }

    private JLabel crearEtiquetaImagen(String ruta) {
        JLabel label = new JLabel("Sin portada", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(120, 150));
        label.setForeground(EstilosUI.DORADO_SUTIL);

        if (ruta != null && new File(ruta).exists()) {
            ImageIcon icono = new ImageIcon(ruta);
            Image imgEscalada = icono.getImage().getScaledInstance(110, 150, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(imgEscalada));
            label.setText("");
        }
        return label;
    }
}