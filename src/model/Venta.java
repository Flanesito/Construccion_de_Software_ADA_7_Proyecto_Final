package model;

public class Venta {
    private int identificador;
    private String cliente;
    private String fechaHora;
    private String detalle;
    private double total;

    public Venta(int identificador, String cliente, String fechaHora, String detalle, double total) {
        this.identificador = identificador;
        this.cliente = cliente;
        this.fechaHora = fechaHora;
        this.detalle = detalle;
        this.total = total;
    }

    public Venta(String cliente, String detalle, double total) {
        this.cliente = cliente;
        this.detalle = detalle;
        this.total = total;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getCliente() {
        return cliente;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public String getDetalle() {
        return detalle;
    }

    public double getTotal() {
        return total;
    }

}
