package factura;

public class Factura {
    private String numeroPieza;
    private String descripcion;
    private int cantidad;
    private double precio;

    public Factura(String numeroPieza, String descripcion, int cantidad, double precio) {
        this.numeroPieza = numeroPieza;
        this.descripcion = descripcion;
        this.cantidad = (cantidad > 0) ? cantidad : 0;
        this.precio = (precio > 0) ? precio : 0.0;
    }

    public double obtenerMontoFactura() {
        return cantidad * precio;
    }
}