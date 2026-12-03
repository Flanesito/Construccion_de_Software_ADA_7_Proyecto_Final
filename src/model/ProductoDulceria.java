package model;

public class ProductoDulceria {
    private int identificador;
    private String nombre;
    private String descripcion;
    private double precio;

    public ProductoDulceria(int identificador, String nombre, String descripcion, double precio) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
