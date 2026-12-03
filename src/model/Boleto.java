package model;

public class Boleto {
    private String nombrePelicula;
    private String asientoReservado;
    private double precio;

    public Boleto(String nombrePelicula, String asientoReservado, double precio) {
        this.nombrePelicula = nombrePelicula;
        this.asientoReservado = asientoReservado;
        this.precio = precio;
    }

    public String getNombrePelicula() {
        return nombrePelicula;
    }

    public String getAsientoReservado() {
        return asientoReservado;
    }

    public double getPrecio() {
        return precio;
    }

    // Protege contra valores nulos antes de evaluar el texto y reduce la complejidad del metodo
    public boolean esAsientoValido() {
        return precio > 0 && asientoReservado != null && !asientoReservado.isEmpty();
    }
}
