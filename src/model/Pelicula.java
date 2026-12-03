package model;

public class Pelicula {
    private int identificador;
    private String titulo;
    private double precioBoleto;
    private String rutaImagen;

    public Pelicula(int identificador, String titulo, double precioBoleto, String rutaImagen) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.precioBoleto = precioBoleto;
        this.rutaImagen = rutaImagen;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPrecioBoleto() {
        return precioBoleto;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    @Override 
    public String toString() {
        return titulo;
    }
}
