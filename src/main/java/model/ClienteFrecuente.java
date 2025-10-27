package model;

public class ClienteFrecuente extends Cliente{
    private int puntosFidelidad;
    private double descuento;

    public ClienteFrecuente(String nombre, String cedula, String direccion, int puntosFidelidad, double descuento) {
        super(nombre, cedula, direccion);
        this.puntosFidelidad = puntosFidelidad;
        this.descuento = 0.05;
    }

    public int getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(int puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double calcularDescuento(double total) {
        return total * descuento;
    }
}
