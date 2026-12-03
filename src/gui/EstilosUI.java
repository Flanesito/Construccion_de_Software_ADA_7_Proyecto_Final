package gui;

import javax.swing.*;
import java.awt.*;

public class EstilosUI {
    public static final Color AZUL_FONDO = new Color(15, 23, 42);
    public static final Color AZUL_TARJETA = new Color(25, 39, 70);
    public static final Color DORADO_SUTIL = new Color(212, 175, 55);
    public static final Color TEXTO_CLARO = new Color(241, 245, 249);

    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FUENTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);

    public static JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(AZUL_TARJETA);
        boton.setForeground(TEXTO_CLARO);
        boton.setFont(FUENTE_BOTON);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DORADO_SUTIL, 1),
            BorderFactory.createEmptyBorder(12, 24, 12, 24)
        ));
        return boton;
    }
}
